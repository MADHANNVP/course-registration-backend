package com.Course_Regestration_System_Application.Repo;

import com.Course_Regestration_System_Application.Model.CourseRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRegistryRepo extends JpaRepository<CourseRegistry , Integer> {
}
