package com.example.exam.exceptions;

import com.example.exam.enums.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class GeneralErrorResponse {
    public String message;
    public ErrorCode code;
}
