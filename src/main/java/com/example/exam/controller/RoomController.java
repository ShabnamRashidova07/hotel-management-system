package com.example.exam.controller;

import com.example.exam.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PatchMapping("/{roomId}/maintenance")
    public void maintenanceRoom(@PathVariable Long roomId) {
        roomService.maintenanceRoom(roomId);
    }

    @PatchMapping("/{roomId}/available")
    public void availableRoom(@PathVariable Long roomId) {
        roomService.availableRoom(roomId);
    }
}
