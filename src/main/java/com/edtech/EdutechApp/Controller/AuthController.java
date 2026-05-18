package com.edtech.EdutechApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edtech.EdutechApp.Models.Student;
import com.edtech.EdutechApp.Services.StudentService;

import java.util.regex.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController 
{

    @Autowired
    StudentService studentService;

    @PostMapping("/mob-login")
    public int login(@RequestParam(name = "mob_no",required = true) String mobile_no)
    {
        if(validateMobileNo(mobile_no)==true)
        {
            return 0;
        }
        else
        {
            return 1;
        }
    }

    @PostMapping("/register")
    public int register(@RequestBody Student student)
    {
        if(student!=null)
        {
            if(validatePassword(student.getPassword())==true && validateEmail(student.getUserName())==true)
            {
                return studentService.registerUser(student);
            }
        }
        return 1;
    }


    @GetMapping("/login")
    public int login(@RequestParam(name = "email",required = true) String email, @RequestParam(name = "password",required = true) String password)
    {
        if(validatePassword(password)==true && validateEmail(email)==true)
        {
            int logged_in = studentService.loginByUserCredentials(email, password);
            return logged_in;
        }
        else if(validateEmail(email)==true && validatePassword(password)==false)
        {
            return -1;
        }
        else if(validateEmail(email)==false && validatePassword(password)==true)
        {
            return -2;
        }
        else
        {
            return 1;
        }
    }

    @PostMapping("/update-student")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student)
    {
            Student s = studentService.updateStudent(student);
            return ResponseEntity.ok(s);
    }

    private boolean validateMobileNo(String mobile_no)
    {
        Pattern mobilePattern = Pattern.compile("^(\\+91)?[789]\\d{9}$");
        Matcher mobMatcher = mobilePattern.matcher(mobile_no);
        if(mobile_no==null)
        {
            return false;
        } 
        else if(mobile_no.isEmpty())
        {
            return false;
        }
        else
        {
            return mobMatcher.matches();
        }
    }

    private boolean validateEmail(String email)
    {
        Pattern emaiPattern = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}$");
        Matcher emMatcher = emaiPattern.matcher(email);
        if(email==null)
        {
            return false;
        }
        else
        {
            if (email.isEmpty()) 
            {
                return false;    
            }
            else
            {
                return emMatcher.matches();
            }
        }
    }

    private boolean validatePassword(String password)
    {
        String passwRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
        Pattern passwPattern = Pattern.compile(passwRegex);
        if(password==null)
        {
            return false;
        }
        else
        {
            if (password.isEmpty()) 
            {
                return false;    
            }
            else
            {
                Matcher matcher = passwPattern.matcher(password);
                return matcher.matches();
            }
        }
    }
}
