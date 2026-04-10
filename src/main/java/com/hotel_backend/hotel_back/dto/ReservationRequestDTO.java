package com.hotel_backend.hotel_back.dto;

import com.hotel_backend.hotel_back.model.RoomType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservationRequestDTO {
    @NotNull(message = "Check-in is required")
    @FutureOrPresent(message = "Check-in must be today or future")
    private LocalDate checkIn;

    @NotNull(message = "Check-out is required")
    private LocalDate checkOut;

    @NotNull(message = "Room type is required")
    private RoomType type;
}