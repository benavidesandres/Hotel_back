package com.hotel_backend.hotel_back.service;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class AccessService {
    // Genera la llave digital
    public String generateDigitalKey() { return UUID.randomUUID().toString(); }
}