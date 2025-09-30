package org.example.foodieapi.dao;

import org.example.foodieapi.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestaurantDao extends JpaRepository<Restaurant,Integer> {
    Optional<Restaurant> findByName(String name);
}
