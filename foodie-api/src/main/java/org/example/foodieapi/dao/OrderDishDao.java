package org.example.foodieapi.dao;

import org.example.foodieapi.entity.OrderedDish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDishDao extends JpaRepository<OrderedDish,Integer> {
}
