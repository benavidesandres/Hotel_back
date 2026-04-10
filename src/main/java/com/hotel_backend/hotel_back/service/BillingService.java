package com.hotel_backend.hotel_back.service;

import com.hotel_backend.hotel_back.model.Reservation;
import org.springframework.stereotype.Service;

@Service
public class BillingService {
    // Genera la factura final en formato texto
    public String generateInvoice(Reservation res) {
        return String.format("Invoice: Reservation %s | Total: $%.2f | Amenities: %s",
                res.getId(), res.getTotalAmount(), String.join(", ", res.getAmenities()));
    }
}