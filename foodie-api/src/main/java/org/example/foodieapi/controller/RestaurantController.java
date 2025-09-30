package org.example.foodieapi.controller;

import org.example.foodieapi.dto.DishDto;
import org.example.foodieapi.dto.ReservationDtoV2;
import org.example.foodieapi.dto.RestaurantDto;
import org.example.foodieapi.service.RestaurantService;
import org.example.foodieapi.util.EntityUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foodie")
public class RestaurantController {
    private final RestaurantService restaurantService;
    @GetMapping("/dishes")
    public List<DishDto> listAllDish(){
        return restaurantService.getAllDishes();
    }
    @GetMapping("/restaurant/{name}")
    public RestaurantDto
    getRestaurantByName(@PathVariable("name") String restaurantName){
        return EntityUtil.
                toRestaurantDto(restaurantService.
                        getRestaurantByName(restaurantName));
    }




    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }
    @GetMapping("/restaurants")
    public List<RestaurantDto> listAllRestaurants() {
        return restaurantService.getAllRestaurants();
    }
    @GetMapping("/{restaurantName}")
    public List<DishDto>
        getDishesByRestaurantId(@PathVariable String restaurantName) {
        return restaurantService.listDishesByRestaurantName(restaurantName);
    }
    @PostMapping("/reservation")
    public ResponseEntity<String>
        createReservation(@RequestBody ReservationDtoV2 reservationDtoV2){
        System.out.println("ReservationName:"+ reservationDtoV2.getCustomerName());
        String responseString = restaurantService.
                saveReservationV2(reservationDtoV2);
        return new ResponseEntity<>(responseString,HttpStatus.CREATED);
    }
//    @PostMapping("/reservation")
//    public ResponseEntity<String>
//        createReservation(@RequestBody ReservationDto reservationDto) {
//        String responseString = restaurantService.saveReservation(reservationDto);
//        return new ResponseEntity<>(responseString, HttpStatus.CREATED);
//    }
}
