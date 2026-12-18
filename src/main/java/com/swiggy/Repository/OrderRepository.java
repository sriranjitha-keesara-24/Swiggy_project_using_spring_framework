package com.swiggy.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swiggy.Restaurant.EntityOrder;

public interface OrderRepository extends JpaRepository<EntityOrder, Long> {
    List<EntityOrder> findByUserId(Long userId);

}
