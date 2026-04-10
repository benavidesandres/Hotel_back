package com.hotel_backend.hotel_back.service;

import com.hotel_backend.hotel_back.model.Room;
import com.hotel_backend.hotel_back.model.RoomType;
import com.hotel_backend.hotel_back.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;

    // Libera la habitación al hacer checkout
    public void releaseRoom(String roomId) {
        roomRepository.findById(roomId).ifPresent(room -> {
            room.setAvailable(true);
            roomRepository.save(room);
        });
    }
}