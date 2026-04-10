package com.hotel_backend.hotel_back.facade;

import com.hotel_backend.hotel_back.dto.ReservationRequestDTO;
import com.hotel_backend.hotel_back.exception.RoomNotAvailableException;
import com.hotel_backend.hotel_back.model.Reservation;
import com.hotel_backend.hotel_back.model.Room;
import com.hotel_backend.hotel_back.repository.ReservationRepository;
import com.hotel_backend.hotel_back.repository.RoomRepository;
import com.hotel_backend.hotel_back.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;
import java.util.UUID;

// Coordina todos los servicios para que el Controller no tenga que hacerlo
@Component
@RequiredArgsConstructor
public class HotelFacade {

    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;
    private final PricingService pricingService;
    private final AmenityService amenityService;
    private final AccessService accessService;
    private final RoomService roomService;
    private final BillingService billingService;

    public Reservation createReservation(ReservationRequestDTO dto) {
        Room room = roomRepository.findAvailableByType(dto.getType())
                .orElseThrow(() -> new RoomNotAvailableException("No " + dto.getType() + " rooms available."));

        room.setAvailable(false);
        roomRepository.save(room);

        double total = pricingService.calculateBasePrice(dto.getCheckIn(), dto.getCheckOut(), dto.getType());

        Reservation res = Reservation.builder()
                .id(UUID.randomUUID().toString())
                .roomId(room.getId())
                .checkIn(dto.getCheckIn())
                .checkOut(dto.getCheckOut())
                .totalAmount(total)
                .build();

        return reservationRepository.save(res);
    }

    public Reservation addAmenity(String reservationId, String amenityType) {
        Reservation res = reservationRepository.findById(reservationId).orElseThrow();
        long nights = ChronoUnit.DAYS.between(res.getCheckIn(), res.getCheckOut());

        double extraCost = amenityService.getAmenityCost(amenityType, nights);
        res.setTotalAmount(res.getTotalAmount() + extraCost);
        res.getAmenities().add(amenityType.toUpperCase());

        return reservationRepository.save(res);
    }

    public String checkIn(String reservationId) {
        Reservation res = reservationRepository.findById(reservationId).orElseThrow();
        res.setAccessCode(accessService.generateDigitalKey());
        res.setCheckInCompleted(true);
        reservationRepository.save(res);
        return "Check-in successful. Digital key: " + res.getAccessCode();
    }

    public String checkOut(String reservationId) {
        Reservation res = reservationRepository.findById(reservationId).orElseThrow();
        roomService.releaseRoom(res.getRoomId());
        return billingService.generateInvoice(res);
    }
}