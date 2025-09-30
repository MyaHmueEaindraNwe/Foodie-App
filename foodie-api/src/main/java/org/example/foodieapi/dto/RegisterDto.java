package org.example.foodieapi.dto;



public record RegisterDto(
        String name,
        String username,
        String password,
        String email
) {

}