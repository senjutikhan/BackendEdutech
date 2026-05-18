package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edtech.EdutechApp.Models.ExamCard;

@Repository
public interface ExamCardRepo extends JpaRepository<ExamCard,Integer>
{

}
