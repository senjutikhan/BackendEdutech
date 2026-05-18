package com.edtech.EdutechApp.Controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edtech.EdutechApp.Models.ExamCard;
import com.edtech.EdutechApp.Models.Rule;
import com.edtech.EdutechApp.Models.Subject;
import com.edtech.EdutechApp.Models.Topic;
import com.edtech.EdutechApp.Models.Widgets;
import com.edtech.EdutechApp.Services.ExamCardService;
import com.edtech.EdutechApp.Services.SubjectService;
import com.edtech.EdutechApp.Services.WidgetService;

@RequestMapping("")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class ExamController {
    @Autowired
    private SubjectService subService;

    @Autowired
    private WidgetService widgetService;

    @Autowired 
    private ExamCardService eCardService;


    @PostMapping("/add-subject")
    public Subject addSubject(@RequestBody Subject subject)
    {
        if (subject != null)
        {
            List<Topic> topics = subject.getTopics();
            List<Rule> rules = subject.getRules();

            List<Topic> newTopics = new ArrayList<>();
            List<Rule> newRules = new ArrayList<>();

            for(int i=0;i<topics.size();i++)
            {
                topics.get(i).setSubject(subject);
                newTopics.add(topics.get(i));
            }

            for(Rule rule:rules)
            {
                rule.setSubject(subject);
                newRules.add(rule);
            }

            subject.setTopics(newTopics);
            subject.setRules(newRules);
            Subject editedSub = subService.addSubject(subject);
            return editedSub;
        }
        return null;

    }

    @PostMapping("/add-subjects")
    public List<Subject> addSubjects(@RequestBody List<Subject> subjects)
    {
        List<Subject> editedSubjects=new ArrayList<>();
        if (subjects != null)
        {
            for(Subject subject:subjects)
            {
                List<Topic> topics = subject.getTopics();
                List<Rule> rules = subject.getRules();
    
                List<Topic> newTopics = new ArrayList<>();
                List<Rule> newRules = new ArrayList<>();
    
                for(int i=0;i<topics.size();i++)
                {
                    topics.get(i).setSubject(subject);
                    newTopics.add(topics.get(i));
                }
    
                for(Rule rule:rules)
                {
                    rule.setSubject(subject);
                    newRules.add(rule);
                }
    
                subject.setTopics(newTopics);
                subject.setRules(newRules);   
                editedSubjects.add(subject);
            }
            return subService.addSubjects(editedSubjects);
        }
        return null;

    }

    @GetMapping("/get-subjects")
    public ResponseEntity<List<Subject>> getSubjects() 
    {
        List<Subject> subjects = subService.findAllSubjects();
        for(Subject subject:subjects)
        {
            subject.setExam_card(null);
        }
        if(subjects==null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/get-subject")
    public ResponseEntity<Subject> getSubject(@RequestParam(name = "sub_id",required = true) int sub_id)
    {
        Subject subject=subService.findSubjectById(sub_id);
        // subject.setWidget(null);
        if(subject==null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(subject);
    }

    @GetMapping("/widgets")
    public  List<Widgets>  getAllWidgets()
    {
        List<Widgets> widgets = widgetService.findallWidgets();
        return (widgets!=null)?widgets:null;
    }

    @GetMapping("/exam-cards")
    public List<ExamCard> getAllExamCards()
    {
        List<ExamCard> examCards=eCardService.getAllExamCards();
        return (examCards!=null)?examCards:null;
    }

    @GetMapping("/exam-card")
    public ExamCard findExamCardById(@RequestParam(name = "sub_id", required = false)int sub_id)
    {
        ExamCard examCard = subService.findExmCard(sub_id);
        return examCard;
    }


}
