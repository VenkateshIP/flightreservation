package com.app.flightreservation.controller;

import com.app.flightreservation.entities.Flight;
import com.app.flightreservation.entities.Reservation;
import com.app.flightreservation.models.FindFlightsRequest;
import com.app.flightreservation.models.ReservationRequest;
import com.app.flightreservation.repos.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/flight")
public class FlightController {
    @Autowired
    FlightRepository flightRepository;

    /*Thymeleaf
    @GetMapping("findFlights")
    public String showFindFlights() {
        return "findFlights";
    }
     */
    @PostMapping("/findFlights")
    public List<Flight> findFLights(@RequestBody FindFlightsRequest findFlightRequest) {
        return flightRepository.findFlights(findFlightRequest.getFromLocation(), findFlightRequest.getToLocation(), findFlightRequest.getDepartureDate());
    }

}
