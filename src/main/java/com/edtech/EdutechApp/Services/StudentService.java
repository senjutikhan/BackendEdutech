package com.edtech.EdutechApp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.edtech.EdutechApp.Models.Student;
import com.edtech.EdutechApp.Repositories.StudentRepo;

@Service
public class StudentService
{
    @Autowired
    private StudentRepo studentRepo;

    public int registerUser(Student student)
    {
        if(student!=null)
        {
            studentRepo.save(student);
            return 0;
        }
        return 1;
    }

    public int loginByUserCredentials(String userName, String password)
    {
        Student s = studentRepo.findByUserName(userName).get(0);
        if(s==null)
        {
            return 1;
        }
        else
        {
            if(password.equals(s.getPassword()))
            {
                return 0;
            }
            else 
            {
                return 1;
            }
        }
    }

    public Student getStudentByID(Long id)
    {
        Student s = studentRepo.findById(id).get(); 
        return s;
    }

    public Student getStudentbyUserName(String userName)
    {
        Student student = studentRepo.findByUserName(userName).get(0);
        if(student!=null)
        {
            return student;
        }
        return null;
    }

    public Student updateStudent(Student student)
    {
        try
        {
            Student newStudent = studentRepo.findByUserName(student.getUserName()).get(0);
            newStudent=student;
            return addStudent(newStudent);    
        } catch (Exception e) 
        {
            e.printStackTrace();
            return null;
        }
    }

    public Student addStudent(Student s)
    {
        return studentRepo.save(s);
    }
}
