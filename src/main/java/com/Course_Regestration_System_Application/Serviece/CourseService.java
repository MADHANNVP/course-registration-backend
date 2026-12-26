package com.Course_Regestration_System_Application.Serviece;

import com.Course_Regestration_System_Application.Model.Course;
import com.Course_Regestration_System_Application.Model.CourseRegistry;
import com.Course_Regestration_System_Application.Repo.CourseRegistryRepo;
import com.Course_Regestration_System_Application.Repo.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRegistryRepo courseRegistryRepo ;

    @Autowired
    private CourseRepo courseRepo ;

    public List<Course> courses() {
        return courseRepo.findAll();
    }


    public List<CourseRegistry> entrolledStudent() {
        return courseRegistryRepo.findAll();
    }

    public String register(String name, String email, String course) {
        CourseRegistry student = new CourseRegistry(name , email , course);
        courseRegistryRepo.save(student);
        return "Congratulations! "+name+" Enrollment Successful for "+course ;
    }
}
