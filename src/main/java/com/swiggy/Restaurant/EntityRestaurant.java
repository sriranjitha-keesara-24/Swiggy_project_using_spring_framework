package com.swiggy.Restaurant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurant")
public class EntityRestaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "restaurantName")
    private String restaurantName;

    @Column(name = "location")
    private String location;

    @Column(name = "rating")
    private double rating;

    @Column(name = "available")
    private String available;

    public void setRestaurantId(Long id) {
        this.id = id;
    }

    public Long getRestaurantId() {
        return id;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantLocation(String location) {
        this.location = location;
    }

    public String getRestaurantLocation() {
        return location;
    }

    public void setRestaurantRating(double rating) {
        this.rating = rating;
    }

    public double getRestaurantRating() {
        return rating;
    }

    public void setRestaurantAvailable(String available) {
        this.available = available;
    }

    public String getRestaurantAvailable() {
        return available;
    }
}