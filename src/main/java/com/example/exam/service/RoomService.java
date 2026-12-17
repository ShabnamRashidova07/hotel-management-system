package com.example.exam.service;

import com.example.exam.entity.RoomEntity;
import com.example.exam.enums.RoomStatus;
import com.example.exam.exceptions.InvalidRoomStatusException;
import com.example.exam.exceptions.RoomNotFoundException;
import com.example.exam.repository.RoomsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomsRepository roomsRepository;

    public void maintenanceRoom(Long roomId) {

        RoomEntity roomEntity = roomsRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFoundException("Room not found"));

        if (roomEntity.getRoomStatus().equals(RoomStatus.OCCUPIED)) {
            throw new InvalidRoomStatusException(
                    "Occupied room cannot be marked for maintenance");
        }

        roomEntity.setRoomStatus(RoomStatus.MAINTENANCE);
    }

    public void availableRoom(Long roomId) {

        RoomEntity room = roomsRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFoundException(
                        "Room not found"));

        if (room.getRoomStatus() != RoomStatus.MAINTENANCE) {
            throw new InvalidRoomStatusException(
                    "Only rooms under maintenance can be marked as available");
        }

        room.setRoomStatus(RoomStatus.AVAILABLE);
    }
}
