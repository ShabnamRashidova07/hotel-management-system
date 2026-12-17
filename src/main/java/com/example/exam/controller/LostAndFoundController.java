package com.example.exam.controller;

import com.example.exam.dto.LostAndFoundRequestDto;
import com.example.exam.dto.LostAndFoundResponseDto;
import com.example.exam.service.LostAndFoundService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lost-and-found")
@RequiredArgsConstructor
public class LostAndFoundController {
    private final LostAndFoundService lostAndFoundService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LostAndFoundResponseDto createReport(@RequestBody LostAndFoundRequestDto lostAndFoundRequestDto) {
        return lostAndFoundService.createReport(lostAndFoundRequestDto);
    }

    @GetMapping("/{id}")
    public LostAndFoundResponseDto getReportById(@PathVariable Long id) {
        return lostAndFoundService.getReportById(id);
    }

    @GetMapping
    public List<LostAndFoundResponseDto> getAllReports() {
        return lostAndFoundService.getAllReports();
    }
}
