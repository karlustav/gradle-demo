package com.karlustav.assessment.core.service;

import com.karlustav.assessment.core.dto.student.StudentPostRequestDto;
import com.karlustav.assessment.core.dto.student.StudentResponseDto;
import com.karlustav.assessment.core.mapper.StudentMapper;
import com.karlustav.assessment.data.entity.StudentEntity;
import com.karlustav.assessment.data.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public Optional<StudentResponseDto> getStudent(Long id) {
        return studentRepository.findById(id)
                .map(studentMapper::toResponseDto)
                .map(this::populateStudyCount);
    }

    public StudentResponseDto postStudent(StudentPostRequestDto studentPostRequestDto) {
        StudentEntity savedStudent = studentRepository.save(studentMapper.toEntity(studentPostRequestDto));
        return populateStudyCount(studentMapper.toResponseDto(savedStudent));
    }

    private StudentResponseDto populateStudyCount(StudentResponseDto studentResponseDto) {
        int studyCount = studentResponseDto.getStudies() == null ? 0 : studentResponseDto.getStudies().size();
        studentResponseDto.setStudyCount(studyCount);
        return studentResponseDto;
    }
}
