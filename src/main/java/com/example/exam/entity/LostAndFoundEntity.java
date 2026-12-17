package com.example.exam.entity;

import com.example.exam.enums.LostAndFoundStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Table(name = "lost-and-founds")
@Entity
public class LostAndFoundEntity {
    @Id
    private Long roomId;
    private String itemName;
    private String description;
    private LocalDate foundDate;
    private String foundBy;
    private LostAndFoundStatus lostAndFoundStatus;
}
