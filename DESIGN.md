# Thiết kế & Luồng nghiệp vụ — Hệ thống Nhà hàng cơ bản

---

## 1. MÔ TẢ CHI TIẾT TỪNG BẢNG

### `roles` — Vai trò người dùng
Định nghĩa các vai trò trong hệ thống. Dùng để kiểm soát quyền truy cập ở tầng service / middleware.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| name | VARCHAR(50) | UNIQUE, NOT NULL | Tên vai trò: `STAFF`, `GUEST` |
| description | TEXT | | Mô tả vai trò |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

**Phân quyền theo vai trò:**

| Hành động | STAFF | GUEST |
|-----------|:-----:|:-----:|
| Xem thực đơn | ✓ | ✓ |
| Thêm / xoá món khỏi đơn | ✓ | ✓ |
| Tạo Order | ✓ | ✓ |
| Xác nhận gửi bếp | ✓ | |
| Huỷ Order | ✓ | |
| Thanh toán | ✓ | |
| Quản lý bàn | ✓ | |
| Quản lý thực đơn (CRUD) | ✓ | |

> `GUEST` đại diện cho khách tự gọi món qua màn hình tại bàn. Không thể thực hiện các thao tác nghiệp vụ như gửi bếp hay thanh toán.

---

### `users` — Tài khoản trong hệ thống
Lưu thông tin tài khoản của nhân viên và khách. Mỗi user gắn với một role xác định quyền hạn.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| full_name | VARCHAR(100) | NOT NULL | Họ tên |
| email | VARCHAR(100) | UNIQUE, NOT NULL | Email đăng nhập |
| phone | VARCHAR(20) | | Số điện thoại |
| password | VARCHAR(255) | NOT NULL | Mật khẩu đã hash (bcrypt) |
| role_id | UUID | FK → roles, NOT NULL | Vai trò của tài khoản |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

---

### `categories` — Danh mục món ăn
Nhóm các món trong thực đơn theo loại để dễ lọc và hiển thị. Thay thế cho cột `category` kiểu string cứng trong bảng `menu`.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| name | VARCHAR(100) | UNIQUE, NOT NULL | Ví dụ: Đồ uống, Món chính, Tráng miệng |
| display_order | INT | NOT NULL, DEFAULT 0 | Thứ tự hiển thị trên menu |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

---

### `menu` — Món ăn trong thực đơn
Toàn bộ các món nhà hàng cung cấp. Giá tại đây là giá hiện tại — khi khách gọi, giá được chép (snapshot) sang `order_menu` nên sửa giá sau không ảnh hưởng đơn cũ.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| name | VARCHAR(150) | NOT NULL | Tên món |
| description | TEXT | | Mô tả món ăn |
| price | DECIMAL(10,2) | NOT NULL, >= 0 | Giá bán hiện tại |
| category_id | UUID | FK → categories, NOT NULL | Thuộc danh mục nào |
| image_url | VARCHAR(500) | | Đường dẫn ảnh món |
| available | BOOLEAN | NOT NULL, DEFAULT true | Có đang phục vụ không |
| is_deleted | BOOLEAN | NOT NULL, DEFAULT false | Soft delete — ẩn khỏi menu, không xoá thật |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

---

### `tables` — Bàn ăn
Quản lý trạng thái từng bàn theo thời gian thực. Một bàn chỉ có thể gắn với một Order đang mở tại một thời điểm.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| table_number | INT | UNIQUE, NOT NULL | Số bàn hiển thị: 1, 2, 3... |
| capacity | INT | NOT NULL, > 0 | Sức chứa tối đa (số người) |
| status | VARCHAR(20) | NOT NULL | `AVAILABLE` / `OCCUPIED` |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

---

### `orders` — Đơn gọi món
Mỗi lần khách ngồi vào bàn và bắt đầu gọi đồ tạo ra một Order. Theo dõi toàn bộ vòng đời từ khi tạo đến khi đóng. Một bàn chỉ có một Order đang mở (status khác PAID / CANCELLED) tại một thời điểm.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| table_id | UUID | FK → tables, NOT NULL | Bàn nào |
| staff_id | UUID | FK → users, NOT NULL | Nhân viên tạo đơn |
| status | VARCHAR(20) | NOT NULL | `PENDING` / `COOKING` / `SERVED` / `PAID` / `CANCELLED` |
| total_amount | DECIMAL(10,2) | NOT NULL, DEFAULT 0 | Tổng tiền (tự tính từ order_menu) |
| note | TEXT | | Ghi chú chung của đơn |
| closed_at | TIMESTAMP | | Thời điểm đóng đơn (PAID hoặc CANCELLED) |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

**Sơ đồ trạng thái:**
```
PENDING → COOKING → SERVED → PAID
   ↓          ↓
CANCELLED  CANCELLED
```

---

### `order_menu` — Chi tiết món trong đơn
Mỗi dòng là một loại món được gọi trong đơn. Lưu giá tại thời điểm gọi (snapshot) để đảm bảo bill không thay đổi khi menu được cập nhật về sau.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| order_id | UUID | FK → orders, NOT NULL | Thuộc đơn nào |
| menu_item_id | UUID | FK → menu, NOT NULL | Món nào |
| quantity | INT | NOT NULL, > 0 | Số lượng |
| price | DECIMAL(10,2) | NOT NULL | Giá tại thời điểm gọi (snapshot từ menu.price) |
| subtotal | DECIMAL(10,2) | NOT NULL | = quantity × price |
| note | TEXT | | Ghi chú riêng cho món: ít đá, không hành... |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

---

### `payment` — Thanh toán
Một đơn hàng có tối đa một bản ghi thanh toán, tạo ra khi khách trả tiền. Quan hệ 1-1 với `orders`.

| Cột | Kiểu | Ràng buộc | Mô tả |
|-----|------|-----------|-------|
| id | UUID | PK | |
| order_id | UUID | UNIQUE FK → orders, NOT NULL | Đơn được thanh toán |
| amount | DECIMAL(10,2) | NOT NULL | Số tiền thực thu |
| method | VARCHAR(20) | NOT NULL | `CASH` / `CARD` / `QR` |
| status | VARCHAR(20) | NOT NULL | `SUCCESS` / `FAILED` / `REFUNDED` |
| transaction_code | VARCHAR(100) | | Mã giao dịch (dùng cho CARD / QR) |
| note | TEXT | | Ghi chú thanh toán |
| paid_at | TIMESTAMP | | Thời điểm thanh toán thành công |
| created_at | TIMESTAMP | NOT NULL | |
| updated_at | TIMESTAMP | NOT NULL | |

---

## 2. LUỒNG NGHIỆP VỤ CHÍNH

### Luồng phục vụ tại bàn

```
[Khách đến]
    │
    ▼
Staff chọn bàn trống
    → table.status: AVAILABLE → OCCUPIED
    │
    ▼
Tạo Order cho bàn
    → order.status: PENDING
    │
    ▼
STAFF hoặc GUEST thêm / xoá món vào Order
    → Tạo / xoá bản ghi order_menu
    → Cập nhật order.total_amount
    │
    ▼
Staff xác nhận gửi bếp
    → order.status: PENDING → COOKING
    │
    ▼
Bếp hoàn thành, mang món ra bàn
    → order.status: COOKING → SERVED
    │
    ▼
Staff xử lý thanh toán
    → Tạo bản ghi payment (status: SUCCESS)
    → order.status: SERVED → PAID
    → order.closed_at = now
    → table.status: OCCUPIED → AVAILABLE
```

### Luồng huỷ Order

```
Order đang ở PENDING hoặc COOKING
    │
    ▼
Staff xác nhận huỷ
    → order.status: CANCELLED
    → order.closed_at = now
    → table.status: AVAILABLE
    → Không tạo Payment
```

---

## 3. API SPEC CƠ BẢN

Base URL: `/api/v1`

Response wrapper chung:
```json
{
  "status": "success | error",
  "code": "200 | 400 | 404 | ...",
  "message": "...",
  "data": { }
}
```

---

### Categories

| Method | Endpoint | Mô tả | Role |
|--------|----------|-------|------|
| GET | `/categories` | Lấy danh sách danh mục | ALL |
| POST | `/categories` | Tạo danh mục mới | STAFF |
| PUT | `/categories/{id}` | Sửa danh mục | STAFF |
| DELETE | `/categories/{id}` | Xoá danh mục | STAFF |

---

### Menu

| Method | Endpoint | Mô tả | Role |
|--------|----------|-------|------|
| GET | `/menu` | Lấy danh sách món (filter: `?categoryId=`, `?available=true`) | ALL |
| GET | `/menu/{id}` | Lấy chi tiết một món | ALL |
| POST | `/menu` | Tạo món mới | STAFF |
| PUT | `/menu/{id}` | Sửa thông tin món | STAFF |
| PATCH | `/menu/{id}/availability` | Bật/tắt món (`available`) | STAFF |
| DELETE | `/menu/{id}` | Soft delete món | STAFF |

**POST/PUT body:**
```json
{
  "name": "Cơm chiên dương châu",
  "description": "...",
  "price": 55000,
  "categoryId": "uuid",
  "imageUrl": "...",
  "available": true
}
```

---

### Tables

| Method | Endpoint | Mô tả | Role |
|--------|----------|-------|------|
| GET | `/tables` | Lấy danh sách bàn (filter: `?status=AVAILABLE`) | ALL |
| GET | `/tables/{id}` | Lấy chi tiết bàn | ALL |
| POST | `/tables` | Thêm bàn mới | STAFF |
| PATCH | `/tables/{id}/status` | Cập nhật trạng thái bàn | STAFF |

---

### Orders

| Method | Endpoint | Mô tả | Role |
|--------|----------|-------|------|
| GET | `/orders` | Lấy danh sách đơn (filter: `?status=`, `?tableId=`) | STAFF |
| GET | `/orders/{id}` | Lấy chi tiết đơn kèm danh sách món | ALL |
| POST | `/orders` | Tạo đơn mới cho bàn | STAFF, GUEST |
| PATCH | `/orders/{id}/status` | Chuyển trạng thái đơn | STAFF |
| DELETE | `/orders/{id}` | Huỷ đơn (→ CANCELLED) | STAFF |

**POST body:**
```json
{
  "tableId": "uuid",
  "note": "Khách dị ứng hải sản"
}
```

**PATCH /orders/{id}/status body:**
```json
{
  "status": "COOKING"
}
```

---

### Order Items (order_menu)

| Method | Endpoint | Mô tả | Role |
|--------|----------|-------|------|
| POST | `/orders/{id}/items` | Thêm món vào đơn | STAFF, GUEST |
| PUT | `/orders/{id}/items/{itemId}` | Sửa số lượng / ghi chú món | STAFF, GUEST |
| DELETE | `/orders/{id}/items/{itemId}` | Xoá món khỏi đơn | STAFF, GUEST |

**POST body:**
```json
{
  "menuItemId": "uuid",
  "quantity": 2,
  "note": "Ít cay"
}
```

> Chỉ cho phép thêm/xoá khi order.status = `PENDING`.

---

### Payments

| Method | Endpoint | Mô tả | Role |
|--------|----------|-------|------|
| POST | `/payments` | Tạo thanh toán cho đơn | STAFF |
| GET | `/payments/{id}` | Lấy chi tiết thanh toán | STAFF |
| GET | `/orders/{id}/payment` | Lấy thanh toán theo đơn | STAFF |

**POST body:**
```json
{
  "orderId": "uuid",
  "method": "CASH",
  "amount": 275000,
  "note": ""
}
```

> Chỉ cho phép tạo payment khi order.status = `SERVED`.
