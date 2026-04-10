package com.hotel_backend.hotel_back.model;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Guarda los datos de la reserva del cliente
@Data
@Builder
public class Reservation {
    private String id;
    private String roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Double totalAmount;
    private String accessCode;

    @Builder.Default
    private boolean isCheckInCompleted = false;

    @Builder.Default
    private List<String> amenities = new ArrayList<>();
}