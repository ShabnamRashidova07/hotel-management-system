package com.example.exam.repository;

import com.example.exam.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomsRepository extends JpaRepository<RoomEntity, Long> {
}
