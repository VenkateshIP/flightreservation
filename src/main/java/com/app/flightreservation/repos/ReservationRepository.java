package com.app.flightreservation.repos;

import com.app.flightreservation.entities.Flight;
import com.app.flightreservation.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

}
