package com.app.flightreservation.repos;

import com.app.flightreservation.entities.Flight;
import com.app.flightreservation.entities.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

}
