package com.example.exam.dto;

import com.example.exam.enums.LostAndFoundStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class LostAndFoundResponseDto {
    private Long id;
    private Long roomId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private String foundBy;
    private LostAndFoundStatus status;
}
