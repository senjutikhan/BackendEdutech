package com.edtech.EdutechApp.Models;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "topics")
public class Topic
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long topic_id;
    private String topicName;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    @JsonIgnore
    private Subject subject;


    public Topic ()
    {

    }

    

    public Topic(String topicName) {
        this.topicName = topicName;
    }



    public long getTopic_id() {
        return topic_id;
    }

    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topic_name) {
        this.topicName = topic_name;
    }



    public Subject getSubject() {
        return subject;
    }



    public void setSubject(Subject subject) {
        this.subject = subject;
    }


    

   

    
    
}
