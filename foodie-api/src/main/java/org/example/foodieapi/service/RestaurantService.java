package org.example.foodieapi.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.foodieapi.dao.DishDao;
import org.example.foodieapi.dao.ReservationDao;
import org.example.foodieapi.dao.RestaurantDao;
import org.example.foodieapi.dto.*;
import org.example.foodieapi.entity.OrderedDish;
import org.example.foodieapi.entity.Reservation;
import org.example.foodieapi.entity.Restaurant;
import org.example.foodieapi.util.EntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class RestaurantService {
    private final RestaurantDao restaurantDao;
    private final DishDao dishDao;
    private final ReservationDao reservationDao;


    public RestaurantService(RestaurantDao restaurantDao, DishDao dishDao,
                             ReservationDao reservationDao) {
        this.restaurantDao = restaurantDao;
        this.dishDao = dishDao;
        this.reservationDao = reservationDao;
    }

    public Restaurant getRestaurantByName(String name) {
        return restaurantDao.findByName(name)
                .orElseThrow(EntityNotFoundException::new);
    }
    @Transactional
    public String saveReservationV2(ReservationDtoV2 reservationDto) {
        Restaurant restaurant =getRestaurantV2(reservationDto);
        List<OrderedDish> list= reservationDto.getOrderedDishes()
                .stream()
                .map(this::toOrderedDish)
                .collect(Collectors.toList());

        Reservation reservation= toReservationV2(reservationDto);
        if(Objects.nonNull(restaurant)){
            restaurant.setId(restaurant.getId());
            list.forEach(orderedDish -> reservation.addOrderedDish(orderedDish));
            restaurant.addReservation(reservation);
            restaurantDao.save(restaurant);
        }
        return "save successful reservation";
    }
    private OrderedDish toOrderedDish(OrderedDishDto orderedDishDto) {
        OrderedDish orderedDish = new OrderedDish();
        BeanUtils.copyProperties(orderedDishDto, orderedDish);
        return orderedDish;
    }

//    @Transactional
//    public String saveReservation(ReservationDto reservationDto) {
//        //System.out.println(reservationDto.getRestaurantName());
//        Restaurant restaurant= getRestaurant(reservationDto);
//        Reservation reservation= toReservation(reservationDto);
//        if(Objects.nonNull(restaurant)){
//            restaurant.setId(restaurant.getId());
//            restaurant.addReservation(reservation);
//            restaurantDao.save(restaurant);
//            return "success reservation saved.";
//        }
//        else{
//            throw new EntityNotFoundException("Restaurant not found");
//        }
//    }
    private Restaurant getRestaurantV2(ReservationDtoV2 reservationDto) {
        return restaurantDao
                .findByName(reservationDto.getRestaurantName())
                .get();
    }

//    private Restaurant getRestaurant(ReservationDto reservationDto) {
//        return restaurantDao
//                .findByName(reservationDto.getRestaurantName())
//                .get();
//    }
    private static Reservation toReservationV2(ReservationDtoV2 reservationDto) {
        return new Reservation(
                reservationDto.getNumberOfGuests(),
                reservationDto.getEmail(),
                reservationDto.getPhoneNumber(),
                reservationDto.getReservationDate(),
                reservationDto.getReservationTime(),
                reservationDto.getTableNumber(),
                reservationDto.getCustomerName()
        );
    }

//    private static Reservation toReservation(ReservationDto reservationDto) {
//        return new Reservation(
//                reservationDto.getNumberOfGuests(),
//                reservationDto.getEmail(),
//                reservationDto.getPhoneNumber(),
//                reservationDto.getReservationDate(),
//                reservationDto.getReservationTime(),
//                reservationDto.getTableNumber(),
//                reservationDto.getCustomerName()
//        );
//    }

    public List<DishDto> getAllDishes(){
        return dishDao.findAll()
                .stream()
                .map(EntityUtil::toDishDto)
                .collect(Collectors.toList());
    }

    public List<RestaurantDto> getAllRestaurants() {
        return restaurantDao.findAll()
                .stream()
                .map(EntityUtil::toRestaurantDto)
                .collect(Collectors.toList());
    }
    public List<DishDto> listDishesByRestaurantName(String restaurantName) {
        return dishDao.findDishByRestaurantName(restaurantName)
                .stream()
                .map(EntityUtil::toDishDto)
                .collect(Collectors.toList());
    }
}
