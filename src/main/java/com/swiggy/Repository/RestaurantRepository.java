package com.swiggy.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swiggy.Restaurant.EntityRestaurant;

public interface RestaurantRepository extends JpaRepository<EntityRestaurant, Long> {
    EntityRestaurant findEntityRestaurantById(Long id);
}
