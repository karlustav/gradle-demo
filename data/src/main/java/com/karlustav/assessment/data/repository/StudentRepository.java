package com.karlustav.assessment.data.repository;

import com.karlustav.assessment.data.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}
