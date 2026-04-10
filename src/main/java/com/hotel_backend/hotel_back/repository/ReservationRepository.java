package com.hotel_backend.hotel_back.repository;

import com.hotel_backend.hotel_back.model.Reservation;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

// Simula la base de datos de reservas
@Repository
public class ReservationRepository {
    private final Map<String, Reservation> db = new ConcurrentHashMap<>();

    public Reservation save(Reservation reservation) {
        db.put(reservation.getId(), reservation);
        return reservation;
    }

    public Optional<Reservation> findById(String id) {
        return Optional.ofNullable(db.get(id));
    }
}