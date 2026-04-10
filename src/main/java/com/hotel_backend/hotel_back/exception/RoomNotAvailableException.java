package com.hotel_backend.hotel_back.exception;

public class RoomNotAvailableException extends RuntimeException {
    public RoomNotAvailableException(String message) { super(message); }
}