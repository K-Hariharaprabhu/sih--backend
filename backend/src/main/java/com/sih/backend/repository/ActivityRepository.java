package com.sih.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sih.backend.model.Activity;
import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    List<Activity> findByStudentId(Long studentId);

    List<Activity> findByFacultyVerifiedFalse();
}