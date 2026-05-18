package com.edtech.EdutechApp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edtech.EdutechApp.Models.ExamCard;
import com.edtech.EdutechApp.Repositories.ExamCardRepo;

import java.util.List;

@Service
public class ExamCardService
{
    @Autowired
    ExamCardRepo examCardRepo;

    public List<ExamCard> getAllExamCards()
    {
        List<ExamCard> examCards = examCardRepo.findAll();
        return examCards;
    }
}
