package org.example.foodieapi.util;

import org.example.foodieapi.dto.DishDto;
import org.example.foodieapi.dto.RestaurantDto;
import org.example.foodieapi.entity.Dish;
import org.example.foodieapi.entity.Restaurant;
import org.springframework.beans.BeanUtils;

public class EntityUtil {
    public static RestaurantDto toRestaurantDto(Restaurant restaurant) {
        RestaurantDto restaurantDto = new RestaurantDto();
        BeanUtils.copyProperties(restaurant, restaurantDto);
        return restaurantDto;
    }
    public static Restaurant toRestaurant(RestaurantDto restaurantDto) {
        Restaurant restaurant = new Restaurant();
        BeanUtils.copyProperties(restaurantDto, restaurant);
        return restaurant;
    }
    public static DishDto toDishDto(Dish dish) {
        DishDto dishDto = new DishDto();
        BeanUtils.copyProperties(dish, dishDto);
        return dishDto;
    }
    public static Dish toDish(DishDto dishDto) {
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDto, dish);
        return dish;
    }
}
