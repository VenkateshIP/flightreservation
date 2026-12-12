package com.app.flightreservation.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

@Entity
@Data
@Table(name = "RESERVATION")
public class Reservation extends AbstractEntity{
    private Boolean checkIn;
    private String numberOfBags;
    @OneToOne
    private Passenger passenger;
    @OneToOne
    private Flight flight;
//    private String departureCity;
//    private String arrivalCity;
//    private Date dateOfDeparture;
//    private Timestamp estimatedDepartureTime;
}
