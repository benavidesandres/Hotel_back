package com.hotel_backend.hotel_back.service;

import org.springframework.stereotype.Service;

@Service
public class AmenityService {
    // Calcula el costo de los servicios extra
    public double getAmenityCost(String type, long nights) {
        return switch (type.toUpperCase()) {
            case "SPA" -> 50.0;
            case "BREAKFAST" -> 15.0 * nights;
            case "TRANSFER" -> 30.0;
            default -> 0.0;
        };
    }
}