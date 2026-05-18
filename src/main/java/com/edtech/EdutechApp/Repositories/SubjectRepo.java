package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;


import com.edtech.EdutechApp.Models.Subject;



@Repository
public interface SubjectRepo extends JpaRepository<Subject,Integer>
{
    
}
