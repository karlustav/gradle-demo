package com.karlustav.assessment.api.controller;

import com.karlustav.assessment.core.dto.student.StudentPostRequestDto;
import com.karlustav.assessment.core.dto.student.StudentResponseDto;
import com.karlustav.assessment.core.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/student/{id}")
    public ResponseEntity<StudentResponseDto> getStudent(@PathVariable("id") Long id) {
        return studentService.getStudent(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/student")
    public StudentResponseDto postStudent(@RequestBody StudentPostRequestDto student) {
        return studentService.postStudent(student);
    }
}
