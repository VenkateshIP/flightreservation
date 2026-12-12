package com.app.flightreservation.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.OptBoolean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.processing.Pattern;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FindFlightsRequest {
    private String fromLocation;
    private String toLocation;
    @JsonFormat(
            shape = JsonFormat.Shape.STRING,
            pattern = "dd-MM-yyyy",
            lenient = OptBoolean.FALSE, // Blocks any time input (e.g., "05-02-2018 10:30:00")
            timezone = "Asia/Kolkata"   // Keeps the date at 00:00:00 IST instead of shifting to UTC
    )
    private Date departureDate;
}
