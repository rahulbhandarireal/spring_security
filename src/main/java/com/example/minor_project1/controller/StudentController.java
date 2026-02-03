package com.example.minor_project1.controller;

import com.example.minor_project1.dtos.CreateStudentRequest;
import com.example.minor_project1.models.Student;
import com.example.minor_project1.models.User;
import com.example.minor_project1.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("")   // open  permit all
    public Student createStudent(@Valid @RequestBody CreateStudentRequest createStudentRequest){
        return studentService.create(createStudentRequest);
    }

    @GetMapping("/{studentId}") // admin
    public Student getStudentDetails(@PathVariable("studentId") Integer studentId){
        return studentService.findById(studentId);
    }

    @GetMapping("/details") // student
    public Student getStudentDetails2(){
        Integer studentId=null;
        // it will be retrieved from the SecurityContext
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        User user= (User) authentication.getPrincipal();
        Integer userId=user.getId();
        return studentService.findById(user.getSourceEntityId());
    }
}
