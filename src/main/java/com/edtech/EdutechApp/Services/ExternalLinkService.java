package com.edtech.EdutechApp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edtech.EdutechApp.Models.ExternalLink;
import com.edtech.EdutechApp.Repositories.ExternalLinkRepo;

import java.util.List;

@Service
public class ExternalLinkService
{
    @Autowired
    ExternalLinkRepo eRepo;

    public ExternalLink addLink(ExternalLink externalLink)
    {
        if(externalLink!=null)
        {
            return eRepo.save(externalLink);
        }
        else
        {
            return null;
        }
    }

    public List<ExternalLink> getLinkById(Long studentId)
    {
        List <ExternalLink> eLinks = eRepo.findByStudentId(studentId);
        return eLinks;
    }
}
