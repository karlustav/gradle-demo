package com.karlustav.assessment.core.service;

import com.karlustav.assessment.core.dto.student.StudentPostRequestDto;
import com.karlustav.assessment.core.dto.student.StudentResponseDto;
import com.karlustav.assessment.core.dto.study.StudyResponseDto;
import com.karlustav.assessment.core.mapper.StudentMapper;
import com.karlustav.assessment.data.entity.StudentEntity;
import com.karlustav.assessment.data.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentService studentService;

    @Test
    void getStudent_whenFound_populatesStudyCount() {
        StudentEntity entity = new StudentEntity();

        StudentResponseDto mappedDto = new StudentResponseDto();
        mappedDto.setStudies(List.of(new StudyResponseDto(), new StudyResponseDto()));

        when(studentRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(studentMapper.toResponseDto(entity)).thenReturn(mappedDto);

        Optional<StudentResponseDto> result = studentService.getStudent(1L);

        assertTrue(result.isPresent());
        assertEquals(2, result.get().getStudyCount());
    }

    @Test
    void getStudent_whenMissing_returnsEmpty() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<StudentResponseDto> result = studentService.getStudent(1L);

        assertTrue(result.isEmpty());
    }

    @Test
    void postStudent_populatesStudyCountFromMappedResponse() {
        StudentPostRequestDto requestDto = new StudentPostRequestDto();
        requestDto.setName("Karl");

        StudentEntity entityToSave = new StudentEntity();
        StudentEntity savedEntity = new StudentEntity();

        StudentResponseDto mappedDto = new StudentResponseDto();
        mappedDto.setStudies(List.of());

        when(studentMapper.toEntity(requestDto)).thenReturn(entityToSave);
        when(studentRepository.save(entityToSave)).thenReturn(savedEntity);
        when(studentMapper.toResponseDto(savedEntity)).thenReturn(mappedDto);

        StudentResponseDto result = studentService.postStudent(requestDto);

        assertEquals(0, result.getStudyCount());
        verify(studentRepository).save(entityToSave);
    }
}
