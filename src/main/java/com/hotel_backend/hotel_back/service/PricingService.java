package com.hotel_backend.hotel_back.service;

import com.hotel_backend.hotel_back.model.RoomType;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class PricingService {
    // Calcula la tarifa cobrando 1.5x en temporada alta (junio a agosto)
    public double calculateBasePrice(LocalDate checkIn, LocalDate checkOut, RoomType type) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights <= 0) nights = 1;
        boolean isHighSeason = checkIn.getMonthValue() >= 6 && checkIn.getMonthValue() <= 8;
        return nights * type.getBasePrice() * (isHighSeason ? 1.5 : 1.0);
    }
}