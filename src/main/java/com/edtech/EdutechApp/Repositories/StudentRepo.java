package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edtech.EdutechApp.Models.Student;
import java.util.List;


@Repository
public interface StudentRepo extends JpaRepository<Student,Long>
{
    List<Student> findByUserName(String userName);

}
