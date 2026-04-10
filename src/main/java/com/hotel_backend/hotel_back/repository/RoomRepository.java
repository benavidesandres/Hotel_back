package com.hotel_backend.hotel_back.repository;

import com.hotel_backend.hotel_back.model.Room;
import com.hotel_backend.hotel_back.model.RoomType;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

// Simula la base de datos de habitaciones en memoria
@Repository
public class RoomRepository {

    private final Map<String, Room> db = new ConcurrentHashMap<>();

    @PostConstruct // Se ejecuta al iniciar para crear las 15 habitaciones
    public void initRooms() {
        for (int i = 1; i <= 5; i++) db.put("10" + i, Room.builder().id("10" + i).type(RoomType.SINGLE).isAvailable(true).build());
        for (int i = 1; i <= 7; i++) db.put("20" + i, Room.builder().id("20" + i).type(RoomType.DOUBLE).isAvailable(true).build());
        for (int i = 1; i <= 3; i++) db.put("30" + i, Room.builder().id("30" + i).type(RoomType.SUITE).isAvailable(true).build());
    }

    public Optional<Room> findAvailableByType(RoomType type) {
        return db.values().stream().filter(r -> r.getType() == type && r.isAvailable()).findFirst();
    }

    public Room save(Room room) {
        db.put(room.getId(), room);
        return room;
    }

    public Optional<Room> findById(String id) {
        return Optional.ofNullable(db.get(id));
    }
}