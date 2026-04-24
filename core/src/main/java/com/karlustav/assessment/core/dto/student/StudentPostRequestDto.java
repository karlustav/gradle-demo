package com.karlustav.assessment.core.dto.student;

import com.karlustav.assessment.core.dto.study.StudyPostRequestDto;
import lombok.Data;

import java.util.List;

@Data
public class StudentPostRequestDto {
    private String name;
    private List<StudyPostRequestDto> studies;
}
