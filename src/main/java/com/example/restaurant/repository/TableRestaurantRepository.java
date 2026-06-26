package com.example.restaurant.repository;

import com.example.restaurant.entity.TableRestaurant;

import com.example.restaurant.enums.TableStatus;
import jakarta.validation.constraints.NotBlank;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TableRestaurantRepository extends JpaRepository<TableRestaurant, UUID> {
    boolean existsByTableNumber(@NotBlank int tableNumber);

    List<TableRestaurant> findByStatus(TableStatus statusStr);

}
