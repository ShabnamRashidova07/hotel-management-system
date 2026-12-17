package com.example.exam.mapper;

import com.example.exam.dto.LostAndFoundResponseDto;
import com.example.exam.entity.LostAndFoundEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public abstract class LostAndFoundMapper {
    public abstract LostAndFoundResponseDto mapToLostAndFoundResponseDto(LostAndFoundEntity lostAndFoundEntity);
}
