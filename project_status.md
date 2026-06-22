# 📊 Trạng thái Dự án — Restaurant API

## Tổng quan

Dự án là một **REST API quản lý nhà hàng** xây dựng bằng **Spring Boot 3.5 + PostgreSQL + JPA/Hibernate**.
Stack: Java 17, Lombok, Spring Validation, không có Spring Security.

---

## ✅ Đã hoàn thành

### Tầng Entity (9/9 — 100%)
Tất cả các Entity đã được tạo đầy đủ theo thiết kế DESIGN.md:

| Entity | File | Trạng thái |
|--------|------|-----------|
| Role | `Role.java` | ✅ |
| User | `User.java` | ✅ |
| Category | `Category.java` | ✅ |
| Menu | `Menu.java` | ✅ |
| TableRestaurant | `TableRestaurant.java` | ✅ |
| Order | `Order.java` | ✅ |
| OrderMenu | `OrderMenu.java` | ✅ |
| Payment | `Payment.java` | ✅ |
| BaseEntity | `BaseEntity.java` | ✅ |

### Tầng Repository (8/8 — 100%)
Tất cả Repository đã được tạo.

### Tầng Service — Interface (8/8 — 100%)
Tất cả interface đã được định nghĩa.

### Tầng DTO (đã có cấu trúc thư mục)
Có 8 package DTO tương ứng cho từng module.

### Tầng Mapper (có nhưng chưa đồng đều)
`CategoryMapper`, `MenuMapper`, `TableRestaurantMapper` đã có logic. Các mapper khác còn trống.

### Tầng Service Impl — đã implement một phần

| ServiceImpl | Trạng thái | Ghi chú |
|-------------|-----------|---------|
| `CategoryServiceImpl` | ✅ **Hoàn chỉnh** | CRUD đầy đủ, validation tên trùng |
| `MenuServiceImpl` | ✅ **Hoàn chỉnh** | CRUD đầy đủ |
| `TableRestaurantServiceImpl` | ✅ **Hoàn chỉnh** | CRUD + update status |
| `OrderServiceImpl` | ❌ **Rỗng** | Tất cả method trả về `null` |
| `OrderMenuServiceImpl` | ⚠️ **Bộ khung** | Chỉ có `getOrderMenu()` cơ bản |
| `PaymentServiceImpl` | ⚠️ **Bộ khung** | Chỉ có `getPayment()` cơ bản |
| `RoleServiceImpl` | ⚠️ **Bộ khung** | Chưa đủ logic nghiệp vụ |
| `UserServiceImpl` | ⚠️ **Bộ khung** | Chưa đủ logic nghiệp vụ |

### Tầng Controller — đã có nhưng chưa đầy đủ

| Controller | Trạng thái | Ghi chú |
|-----------|-----------|---------|
| `CategoryController` | ✅ **Hoàn chỉnh** | GET, POST, PUT, DELETE |
| `TableRestaurantController` | ✅ **Hoàn chỉnh** | GET, POST, PATCH status |
| `MenuController` | ⚠️ **Một phần** | Cần kiểm tra |
| `OrderController` | ❌ **Rỗng** | Tất cả đều comment out |
| `OrderMenuController` | ❌ **Rỗng/chưa đủ** | |
| `PaymentController` | ❌ **Rỗng/chưa đủ** | |

### Exception Handling — Rỗng
- `GlobalExceptionHandler` đã có class nhưng **không có handler nào** được implement
- `ResourceNotFoundException` và `ResourceAlreadyExistsException` đã có

### Config — Rỗng
- Thư mục `config/` hoàn toàn trống (không có CORS config, không có response wrapper)

---

## ❌ Còn thiếu / Cần làm tiếp

### 🔴 Ưu tiên cao — Core business logic

1. **`OrderServiceImpl`** — implement toàn bộ:
   - `createOrder()`: tạo đơn mới, đặt status=PENDING, chuyển bàn→OCCUPIED
   - `getOrders()`: lấy danh sách, filter by status/tableId
   - `updateOrderStatus()`: chuyển trạng thái (PENDING→COOKING→SERVED→PAID)
   - `cancelOrder()`: huỷ đơn → CANCELLED, bàn→AVAILABLE

2. **`OrderMenuServiceImpl`** — implement:
   - `addItem()`: thêm món vào đơn (chỉ khi status=PENDING, snapshot giá)
   - `updateItem()`: sửa số lượng / ghi chú
   - `deleteItem()`: xoá món, cập nhật `total_amount`

3. **`PaymentServiceImpl`** — implement:
   - `createPayment()`: chỉ khi status=SERVED, tạo payment, đổi order→PAID, bàn→AVAILABLE

4. **`OrderController`** — mở comment và implement đầy đủ endpoints

5. **`OrderMenuController`** — implement POST/PUT/DELETE `/orders/{id}/items`

6. **`PaymentController`** — implement POST `/payments`

### 🟡 Ưu tiên trung — Chất lượng code

7. **`GlobalExceptionHandler`** — thêm các `@ExceptionHandler`:
   - Handle `ResourceNotFoundException` → 404
   - Handle `ResourceAlreadyExistsException` → 409
   - Handle `MethodArgumentNotValidException` → 400 (validation errors)
   - Handle `Exception` chung → 500

8. **Response wrapper chuẩn** — tạo class `ApiResponse<T>` theo spec trong DESIGN.md:
   ```json
   { "status": "success", "code": 200, "message": "...", "data": {} }
   ```
   Áp dụng cho tất cả controller.

9. **CORS Config** — thêm `WebMvcConfigurer` trong `config/` để cho phép frontend gọi API

### 🟠 Ưu tiên trung — Tính đúng đắn nghiệp vụ

10. **Validation business rules**:
    - Không cho tạo Order khi bàn đang OCCUPIED
    - Chỉ cho thêm món khi Order.status = PENDING
    - Chỉ tạo Payment khi Order.status = SERVED
    - Không cho phép chuyển trạng thái ngược (e.g. PAID → PENDING)

11. **Tính lại `total_amount`** tự động sau mỗi thêm/xoá/sửa món trong đơn

12. **OrderMapper, PaymentMapper, UserMapper** — implement đầy đủ (hiện đang rỗng)

### 🟢 Ưu tiên thấp — Hoàn thiện

13. **`UserService` + `UserController`** — CRUD user cơ bản

14. **`RoleService` + `RoleController`** — seed dữ liệu role STAFF/GUEST

15. **Data seeder** — thêm data mẫu (roles, admin user)

16. **Filter parameters** — `?status=`, `?categoryId=`, `?available=true` cho GET endpoints

17. **Spring Security + JWT** — xác thực & phân quyền STAFF/GUEST (nếu muốn nâng cao)

---

## 🗺️ Lộ trình đề xuất

```
Tuần 1 — Hoàn thiện nghiệp vụ cốt lõi
├── Step 1: GlobalExceptionHandler + ApiResponse wrapper
├── Step 2: OrderServiceImpl + OrderController  
├── Step 3: OrderMenuServiceImpl + OrderMenuController
└── Step 4: PaymentServiceImpl + PaymentController

Tuần 2 — Chất lượng & Hoàn thiện
├── Step 5: Business validation (state machine orders)
├── Step 6: UserService + CORS config
├── Step 7: Mapper hoàn chỉnh + Response chuẩn hóa
└── Step 8: Test với Postman collection đầy đủ
```

---

> [!IMPORTANT]
> **Bước tiếp theo ngay lập tức**: Implement `GlobalExceptionHandler` và `ApiResponse<T>` wrapper trước, vì 2 thứ này là nền tảng cho tất cả controller. Sau đó implement `OrderServiceImpl` vì đây là nghiệp vụ trung tâm của hệ thống.
