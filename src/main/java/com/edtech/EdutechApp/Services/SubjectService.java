package com.edtech.EdutechApp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edtech.EdutechApp.Models.ExamCard;

import com.edtech.EdutechApp.Models.Subject;
import com.edtech.EdutechApp.Repositories.SubjectRepo;





import java.util.List;


@Service
public class SubjectService
{
    @Autowired
    private SubjectRepo subjectRepo;

    public Subject addSubject(Subject subject)
    {
        return subjectRepo.save(subject);
    }

    public List<Subject> addSubjects(List<Subject> subjects)
    {
        return subjectRepo.saveAll(subjects);
    }

    public Subject findSubjectById(int sub_id)
    {
        try
        {
        Subject subject=subjectRepo.findById(sub_id).get();
        if(subject==null)
        {
            return null;
        }
        else
        {
            return subject;
        }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            return null;
        }
        
    }

    public List<Subject> findAllSubjects()
    {
        List<Subject> subjects = subjectRepo.findAll();
        return (subjects!=null)?subjects:null;
    }

    public ExamCard findExmCard(int sub_id)
    {
        Subject subject = subjectRepo.findById(sub_id).get();
        ExamCard exam_card = subject.getExam_card();
        return (exam_card!=null)?exam_card:null;
    }
}
