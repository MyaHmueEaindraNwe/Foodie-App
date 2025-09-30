package org.example.foodieapi.dao;

import org.example.foodieapi.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationDao extends JpaRepository<Reservation,Integer> {
}
