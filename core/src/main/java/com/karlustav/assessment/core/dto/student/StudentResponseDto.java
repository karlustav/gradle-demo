package com.karlustav.assessment.core.dto.student;

import com.karlustav.assessment.core.dto.study.StudyResponseDto;
import lombok.Data;

import java.util.List;

@Data
public class StudentResponseDto {
    private String name;
    private List<StudyResponseDto> studies;
    private int studyCount;
}
