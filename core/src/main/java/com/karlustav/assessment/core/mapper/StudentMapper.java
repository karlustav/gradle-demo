package com.karlustav.assessment.core.mapper;

import com.karlustav.assessment.core.dto.student.StudentPostRequestDto;
import com.karlustav.assessment.core.dto.student.StudentResponseDto;
import com.karlustav.assessment.core.dto.study.StudyPostRequestDto;
import com.karlustav.assessment.core.dto.study.StudyResponseDto;
import com.karlustav.assessment.data.entity.StudentEntity;
import com.karlustav.assessment.data.entity.StudyEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class StudentMapper {
    public StudentResponseDto toResponseDto(StudentEntity studentEntity) {
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setName(studentEntity.getName());

        List<StudyEntity> studyEntities = studentEntity.getStudies() == null
                ? Collections.emptyList()
                : studentEntity.getStudies();

        List<StudyResponseDto> studyDtos = studyEntities.stream()
                .map(this::toResponseDto)
                .toList();

        studentResponseDto.setStudies(studyDtos);

        return studentResponseDto;
    }

    public StudentEntity toEntity(StudentPostRequestDto studentPostRequestDto) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setName(studentPostRequestDto.getName());

        List<StudyPostRequestDto> studyDtos = studentPostRequestDto.getStudies() == null
                ? Collections.emptyList()
                : studentPostRequestDto.getStudies();

        List<StudyEntity> studyEntities = new ArrayList<>();
        for (StudyPostRequestDto studyDto : studyDtos) {
            StudyEntity studyEntity = toEntity(studyDto);
            studyEntity.setStudent(studentEntity);
            studyEntities.add(studyEntity);
        }

        studentEntity.setStudies(studyEntities);
        return studentEntity;
    }

    private StudyResponseDto toResponseDto(StudyEntity studyEntity) {
        StudyResponseDto studyDto = new StudyResponseDto();
        studyDto.setProgrammeName(studyEntity.getProgrammeName());
        studyDto.setInstitutionCode(studyEntity.getInstitutionCode());
        studyDto.setStudyStartDate(studyEntity.getStudyStartDate());
        studyDto.setStudyEndDate(studyEntity.getStudyEndDate());
        return studyDto;
    }

    private StudyEntity toEntity(StudyPostRequestDto studyDto) {
        StudyEntity studyEntity = new StudyEntity();
        studyEntity.setProgrammeName(studyDto.getProgrammeName());
        studyEntity.setInstitutionCode(studyDto.getInstitutionCode());
        studyEntity.setStudyStartDate(studyDto.getStudyStartDate());
        studyEntity.setStudyEndDate(studyDto.getStudyEndDate());
        return studyEntity;
    }
}
