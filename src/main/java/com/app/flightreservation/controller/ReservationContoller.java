package com.app.flightreservation.controller;

import com.app.flightreservation.entities.Flight;
import com.app.flightreservation.entities.Reservation;
import com.app.flightreservation.models.ReservationRequest;
import com.app.flightreservation.models.ReservationUpdateRequest;
import com.app.flightreservation.repos.FlightRepository;
import com.app.flightreservation.repos.ReservationRepository;
import com.app.flightreservation.services.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/res")
public class ReservationContoller {
    @Autowired
    FlightRepository flightRepository;
    @Autowired
    ReservationRepository reservationRepository;
    @Autowired
    ReservationService reservationService;

    @GetMapping("/showCompleteReservation/{flightId}")
    public Flight showCompleteReservation(@PathVariable("flightId") Long flightId) {
        return flightRepository.findById(flightId).orElseThrow(() -> new IllegalArgumentException("Flight with ID " + flightId + " does not exist."));
    }

    @GetMapping("/findReservationById")
    public Reservation findReservationById(@RequestParam("reservationId") Long reservationId) {
        return reservationService.findReservationById(reservationId);
    }

    @PostMapping("/completeReservation")
    public String completeReservation(@RequestBody ReservationRequest reservationRequest) {
        Reservation reservation;
        try {
            reservation = reservationService.bookFlight(reservationRequest);
        } catch (Exception e) {
            return "Error occurred while creating reservation: " + e.getMessage();
        }
        return "Reservation created successfully for : " + reservation;
    }

    @PutMapping("/updateReservation")
    public String updateReservation(@RequestBody ReservationUpdateRequest reservationRequest) {
        Reservation reservation = reservationService.updateReservation(reservationRequest);
        return "Reservation updated successfully for : " + reservation;
    }

    @DeleteMapping("/deleteReservation/{id}")
    public String deleteReservation(@PathVariable("id") Long id) {
        try {
            reservationRepository.deleteById(id);
            return "Reservation with ID " + id + " deleted successfully.";
        } catch (Exception e) {
            return "Error occurred while deleting reservation: " + e.getMessage();
        }
    }
}
