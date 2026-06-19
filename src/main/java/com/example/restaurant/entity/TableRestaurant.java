package com.example.restaurant.entity;

import com.example.restaurant.entity.enums.TableStatus;
import jakarta.persistence.*;

import lombok.*;

@Getter
@Setter
@Table(name = "restaurant_tables")
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TableRestaurant extends BaseEntity {
    @Column(name = "table_number")
    private int tableNumber;

    @Column(name = "capacity")
    private int capacity;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private TableStatus status;
}
