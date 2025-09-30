package org.example.foodieapi.dao;

import org.example.foodieapi.entity.Category;
import org.example.foodieapi.entity.IdClass;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryDao extends JpaRepository<Category, Integer> {
}
