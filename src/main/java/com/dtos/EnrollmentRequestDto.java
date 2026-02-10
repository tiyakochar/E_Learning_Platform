package com.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EnrollmentRequestDto {
    int u_id;
    int c_id;

    LocalDateTime enrollment_at;
}
