package com.example.exam.service;

import com.example.exam.dto.LostAndFoundRequestDto;
import com.example.exam.dto.LostAndFoundResponseDto;
import com.example.exam.entity.LostAndFoundEntity;
import com.example.exam.entity.RoomEntity;
import com.example.exam.enums.LostAndFoundStatus;
import com.example.exam.exceptions.*;
import com.example.exam.mapper.LostAndFoundMapper;
import com.example.exam.repository.LostAndFoundRepository;
import com.example.exam.repository.RoomsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LostAndFoundService {

    private final LostAndFoundRepository lostAndFoundRepository;
    private final RoomsRepository roomsRepository;
    private final LostAndFoundMapper lostAndFoundMapper;

    @Transactional
    public LostAndFoundResponseDto createReport(LostAndFoundRequestDto requestDto) {

        roomsRepository.findById(requestDto.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Room not found"));

        if (requestDto.getFoundDate().isAfter(LocalDate.now())) {
            throw new InvalidLostAndFoundException("Found date cannot be in the future");
        }

        LostAndFoundEntity lostAndFoundEntity = new LostAndFoundEntity();

        lostAndFoundEntity.setItemName(requestDto.getItemName());
        lostAndFoundEntity.setDescription(requestDto.getDescription());
        lostAndFoundEntity.setFoundBy(requestDto.getFoundBy());
        lostAndFoundEntity.setFoundDate(requestDto.getFoundDate());
        lostAndFoundEntity.setRoomId(requestDto.getRoomId());
        lostAndFoundEntity.setLostAndFoundStatus(LostAndFoundStatus.FOUND);

        lostAndFoundRepository.save(lostAndFoundEntity);

        return lostAndFoundMapper.mapToLostAndFoundResponseDto(lostAndFoundEntity);
    }

    @Transactional
    public LostAndFoundResponseDto getReportById(Long id) {

        LostAndFoundEntity lostAndFoundEntity = lostAndFoundRepository.findById(id)
                .orElseThrow(() -> new ReportNotFoundException("Lost and found report not found"));

        return lostAndFoundMapper.mapToLostAndFoundResponseDto(lostAndFoundEntity);
    }

    @Transactional
    public List<LostAndFoundResponseDto> getAllReports() {

        return lostAndFoundRepository.findAll()
                .stream()
                .map(lostAndFoundMapper::mapToLostAndFoundResponseDto)
                .toList();
    }
}
