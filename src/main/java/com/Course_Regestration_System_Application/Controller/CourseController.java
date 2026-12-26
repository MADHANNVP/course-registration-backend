package com.Course_Regestration_System_Application.Controller;

import com.Course_Regestration_System_Application.Model.Course;
import com.Course_Regestration_System_Application.Model.CourseRegistry;
import com.Course_Regestration_System_Application.Serviece.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {

    @Autowired
    private CourseService courseService ;

    @GetMapping("/courses")
    public List<Course> courses(){
        return courseService.courses();
    }

    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> entrolledStudent(){
        return courseService.entrolledStudent() ;
    }

    @PostMapping("/course/register")
    public String register(@RequestParam("name") String name , @RequestParam("email") String email , @RequestParam("course") String course ){
        return courseService.register(name , email , course);
    }


}
