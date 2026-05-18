package com.edtech.EdutechApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edtech.EdutechApp.Models.Student;
import com.edtech.EdutechApp.Services.StudentService;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/student")
public class StudentController 
{

    @Autowired
    private StudentService studentService;
    
    @GetMapping("/get-student")
    public ResponseEntity<Student> getStudent(@RequestParam(value = "email")String email)
    {
        if(email!=null)
        {
            Student student = studentService.getStudentbyUserName(email);
            if(student!=null)
            {
                return ResponseEntity.ok(student);
            }

        }
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }
}
