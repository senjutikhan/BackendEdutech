package com.edtech.EdutechApp.Models;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;




@Entity
@Table(name = "student_table")
public class Student 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long studentId;

    private String userName;
    private String password;
    private String fullName;
    private String enrolledIn;
    private String sessionEnd;






    public Student()
    {

    }

    public Student(String userName,String password)
    {
        this.userName=userName;
        this.password=password;
    }

    

    public Student(String userName, String password, String fullName, String enrolledIn, String sessionEnd) {
        this.userName = userName;
        this.password = password;
        this.fullName = fullName;
        this.enrolledIn = enrolledIn;
        this.sessionEnd = sessionEnd;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEnrolledIn() {
        return enrolledIn;
    }

    public void setEnrolledIn(String enrolledIn) {
        this.enrolledIn = enrolledIn;
    }

    public String getSessionEnd() {
        return sessionEnd;
    }

    public void setSessionEnd(String sessionEnd) {
        this.sessionEnd = sessionEnd;
    }

}
