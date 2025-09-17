package com.flipperch.student_backend.resources;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.flipperch.student_backend.models.Course;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@CrossOrigin
public class CourseController {

    private List<Course> courses = List.of(
            new Course(1, "Engenharia de Sistemas"),
            new Course(2, "Engenharia Industrial"),
            new Course(3, "Engenharia em Telecomunicações"),
            new Course(4, "Licenciatura en Administração de Empresas"),
            new Course(5, "Licenciatura en Economia"),
            new Course(6, "Licenciatura en Contabilidade e Finanças"));

    @GetMapping("courses")
    public List<Course> getCourses() {
        return courses;
    }
}