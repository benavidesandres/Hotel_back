package com.hotel_backend.hotel_back.controller;

import com.hotel_backend.hotel_back.dto.ReservationRequestDTO;
import com.hotel_backend.hotel_back.facade.HotelFacade;
import com.hotel_backend.hotel_back.model.Reservation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotel")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class HotelController {

    private final HotelFacade hotelFacade;

    @PostMapping("/reserve")
    public ResponseEntity<Reservation> reserve(@Valid @RequestBody ReservationRequestDTO dto) {
        return ResponseEntity.ok(hotelFacade.createReservation(dto));
    }

    @PostMapping("/amenities/{reservationId}")
    public ResponseEntity<Reservation> addAmenity(@PathVariable String reservationId, @RequestParam String type) {
        return ResponseEntity.ok(hotelFacade.addAmenity(reservationId, type));
    }

    @PutMapping("/checkin/{reservationId}")
    public ResponseEntity<String> checkIn(@PathVariable String reservationId) {
        return ResponseEntity.ok(hotelFacade.checkIn(reservationId));
    }

    @PutMapping("/checkout/{reservationId}")
    public ResponseEntity<String> checkOut(@PathVariable String reservationId) {
        return ResponseEntity.ok(hotelFacade.checkOut(reservationId));
    }
}