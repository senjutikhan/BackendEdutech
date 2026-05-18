package com.edtech.EdutechApp.Models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sub_id;

    private String sub_code;

    private String sub_name;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "exam_card")
    private ExamCard exam_card;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "widget")
    private Widgets widget;

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    private List<Topic> topics = new ArrayList<>();

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    private List<Rule> rules = new ArrayList<>();

    public Subject() {
    }

    public Subject(String sub_code, String sub_name, ExamCard exam_card, Widgets widget) {
        this.sub_code = sub_code;
        this.sub_name = sub_name;
        this.exam_card = exam_card;
        this.widget = widget;
    }

    public Subject(String sub_code, String sub_name, ExamCard exam_card, Widgets widget, List<Topic> topics,
            List<Rule> rules) {
        this.sub_code = sub_code;
        this.sub_name = sub_name;
        this.exam_card = exam_card;
        this.widget = widget;
        this.topics = topics;
        this.rules = rules;
    }

    public int getSub_id() {
        return sub_id;
    }

    public void setSub_id(int sub_id) {
        this.sub_id = sub_id;
    }

    public String getSub_code() {
        return sub_code;
    }

    public void setSub_code(String sub_code) {
        this.sub_code = sub_code;
    }

    public ExamCard getExam_card() {
        return exam_card;
    }

    public void setExam_card(ExamCard exam_card) {
        this.exam_card = exam_card;
    }

    public Widgets getWidget() {
        return widget;
    }

    public void setWidget(Widgets widget) {
        this.widget = widget;
    }

    public String getSub_name() {
        return sub_name;
    }

    public void setSub_name(String sub_name) {
        this.sub_name = sub_name;
    }

    public List<Topic> getTopics() {
        return topics;
    }

    public void setTopics(List<Topic> topics) {
        this.topics = topics;
    }

    public List<Rule> getRules() {
        return rules;
    }

    public void setRules(List<Rule> rules) {
        this.rules = rules;
    }

}
