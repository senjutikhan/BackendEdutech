package com.edtech.EdutechApp.Models;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name = "exam_card")
public class ExamCard
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int exam_card_id;

    private String timing;


    public ExamCard()
    {
    }

    public ExamCard(  String timing, List<Topic> topics, List<Rule> rules) {
  
        this.timing = timing;
    }

    public int getExam_card_id() {
        return exam_card_id;
    }

    public void setExam_card_id(int exam_card_id) {
        this.exam_card_id = exam_card_id;
    }

  

  

    public String getTiming() {
        return timing;
    }

    public void setTiming(String timing) {
        this.timing = timing;
    }

  

    

    
}
