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
@Table(name = "rules")
public class Rule
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ruleId;
    private String ruleName;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    @JsonIgnore
    private Subject subject;

    public Rule() 
    {
    }

    

    public Rule(String ruleName, Subject subject) {
        this.ruleName = ruleName;
        this.subject = subject;
    }



    public Rule(String ruleName)
    {
        this.ruleName=ruleName;
    }

    public long getRuleId() {
        return ruleId;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    
        
}
