package com.hotel_backend.hotel_back.model;

import lombok.Builder;
import lombok.Data;

// Representa la habitación física
@Data
@Builder
public class Room {
    private String id;
    private RoomType type;
    private boolean isAvailable;
}