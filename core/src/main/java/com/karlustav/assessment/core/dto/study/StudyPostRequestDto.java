package com.karlustav.assessment.core.dto.study;

import lombok.Data;

import java.time.LocalDate;

@Data
public class StudyPostRequestDto {
    private String programmeName;
    private String institutionCode;
    private LocalDate studyStartDate;
    private LocalDate studyEndDate;
}
