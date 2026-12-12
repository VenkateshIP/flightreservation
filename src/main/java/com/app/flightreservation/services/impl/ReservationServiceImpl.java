package com.app.flightreservation.services.impl;

import com.app.flightreservation.entities.Flight;
import com.app.flightreservation.entities.Passenger;
import com.app.flightreservation.entities.Reservation;
import com.app.flightreservation.models.ReservationRequest;
import com.app.flightreservation.models.ReservationUpdateRequest;
import com.app.flightreservation.repos.FlightRepository;
import com.app.flightreservation.repos.PassengerRepository;
import com.app.flightreservation.repos.ReservationRepository;
import com.app.flightreservation.services.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservationServiceImpl implements ReservationService {
    @Autowired
    FlightRepository flightRepository;
    @Autowired
    PassengerRepository passengerRepository;
    @Autowired
    ReservationRepository reservationRepository;

    @Override
    public Reservation bookFlight(ReservationRequest reservationRequest) {
        Flight flight = flightRepository.findById(reservationRequest.getFlightId())
                .orElseThrow(() -> new IllegalArgumentException("Flight with ID " + reservationRequest.getFlightId() + " does not exist."));
        Passenger passenger = new Passenger();
        passenger.setFirstName(reservationRequest.getPassengerFirstName());
        passenger.setLastName(reservationRequest.getPassengerLastName());
        passenger.setEmail(reservationRequest.getPassengerEmail());
        passenger.setPhone(reservationRequest.getPassengerPhone());

        Passenger savedPassenger = passengerRepository.save(passenger);

        Reservation reservation = new Reservation();
        reservation.setFlight(flight);
        reservation.setPassenger(savedPassenger);
        reservation.setCheckIn(false);
//        reservation.setArrivalCity(flight.getArrivalCity());
//        reservation.setDepartureCity(flight.getDepartureCity());
        reservation.setNumberOfBags(flight.getFlightNumber());
//        reservation.setDateOfDeparture(flight.getDateOfDeparture());
//        reservation.setEstimatedDepartureTime(flight.getEstimatedDepartureTime());
        Reservation savedReservation = reservationRepository.save(reservation);

        return savedReservation;
    }

    @Override
    public Reservation findReservationById(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Flight with ID " + reservationId + " does not exist."));
        return reservation;
    }

    @Override
    public Reservation updateReservation(ReservationUpdateRequest reservation) {
        Reservation existingReservation = reservationRepository.findById(reservation.getReservationId())
                .orElseThrow(() -> new IllegalArgumentException("Reservation with ID " + reservation.getReservationId() + " does not exist."));
        if(existingReservation!=null){
            existingReservation.setCheckIn(reservation.getCheckIn());
            existingReservation.setNumberOfBags(reservation.getNumberOfBags());
            return reservationRepository.save(existingReservation);
        }
        return null;
    }
}
