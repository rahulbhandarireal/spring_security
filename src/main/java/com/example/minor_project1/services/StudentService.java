package com.example.minor_project1.services;

import com.example.minor_project1.dtos.CreateStudentRequest;
import com.example.minor_project1.models.Student;
import com.example.minor_project1.models.User;
import com.example.minor_project1.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    UserService userService;

    @Autowired
    PasswordEncoder passwordEncoder;

    public Student create(CreateStudentRequest createStudentRequest){

        Student student = createStudentRequest.convertTo();
        student = this.studentRepository.save(student);
        User user=new User();
        user.setSourceEntityId(student.getId());
        user.setUsername(createStudentRequest.getUsername());
        user.setPassword(passwordEncoder.encode(createStudentRequest.getPassword()));
        user.setAuthorities("student");

        return student;
    }

    public Student findById(Integer studentId){
        return this.studentRepository.findById(studentId).orElse(null);
    }
}
