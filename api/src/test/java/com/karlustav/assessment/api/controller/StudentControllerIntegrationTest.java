package com.karlustav.assessment.api.controller;

import com.karlustav.assessment.core.dto.student.StudentPostRequestDto;
import com.karlustav.assessment.core.dto.student.StudentResponseDto;
import com.karlustav.assessment.core.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class StudentControllerIntegrationTest {

    private MockMvc mockMvc;

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(studentController).build();
    }

    @Test
    void getStudent_whenFound_returnsOk() throws Exception {
        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName("Karl");
        responseDto.setStudies(List.of());
        responseDto.setStudyCount(0);

        when(studentService.getStudent(1L)).thenReturn(Optional.of(responseDto));

        mockMvc.perform(get("/student/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Karl"))
                .andExpect(jsonPath("$.studyCount").value(0));
    }

    @Test
    void getStudent_whenMissing_returnsNotFound() throws Exception {
        when(studentService.getStudent(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/student/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void postStudent_returnsCreatedStudentData() throws Exception {
        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName("Karl");
        responseDto.setStudies(List.of());
        responseDto.setStudyCount(0);

        when(studentService.postStudent(any(StudentPostRequestDto.class))).thenReturn(responseDto);

        String requestBody = """
                {
                  "name": "Karl",
                  "studies": []
                }
                """;

        mockMvc.perform(post("/student")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Karl"))
                .andExpect(jsonPath("$.studyCount").value(0));
    }
}
