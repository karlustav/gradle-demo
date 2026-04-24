package com.karlustav.assessment.data.repository;

import com.karlustav.assessment.data.entity.StudyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyRepository extends JpaRepository<StudyEntity, Long> {
}
