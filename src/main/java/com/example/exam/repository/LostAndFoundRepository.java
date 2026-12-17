package com.example.exam.repository;

import com.example.exam.entity.LostAndFoundEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostAndFoundRepository extends JpaRepository<LostAndFoundEntity, Long> {
}
