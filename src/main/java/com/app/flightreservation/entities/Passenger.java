package com.app.flightreservation.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

@Entity
@Data
@Table(name = "PASSENGER")
public class Passenger extends AbstractEntity{
    private String firstName;
    private String lastName;
    private String middleName;
    private String email;
    private String phone;
}
