package com.app.flightreservation.models;

import lombok.Data;

@Data
public class ReservationUpdateRequest {
    private Long reservationId;
    private Boolean checkIn;
    private String numberOfBags;
}
