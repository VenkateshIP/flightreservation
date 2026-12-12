package com.app.flightreservation.services;

import com.app.flightreservation.entities.Reservation;
import com.app.flightreservation.models.ReservationRequest;
import com.app.flightreservation.models.ReservationUpdateRequest;

public interface ReservationService {
    Reservation bookFlight(ReservationRequest reservationRequest);

    Reservation findReservationById(Long reservationId);

    Reservation updateReservation(ReservationUpdateRequest reservationRequest);
}
