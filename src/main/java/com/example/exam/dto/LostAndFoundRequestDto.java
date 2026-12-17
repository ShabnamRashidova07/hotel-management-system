package com.example.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class LostAndFoundRequestDto {
    private Long roomId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private String foundBy;
}
