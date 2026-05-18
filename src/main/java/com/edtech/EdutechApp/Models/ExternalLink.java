package com.edtech.EdutechApp.Models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ExternalLink 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long linkId;

    private String linkUrl;
    private String linkName;
    private String linkIcon;
    private Long studentId;

 

    public ExternalLink()
    {

    }

    public ExternalLink(String linkUrl, String linkName, String linkIcon, Long studentId) {
        this.linkUrl = linkUrl;
        this.linkName = linkName;
        this.linkIcon = linkIcon;
        this.studentId=studentId;
    }

   


    public long getLinkId() {
        return linkId;
    }

    public void setLinkId(long linkId) {
        this.linkId = linkId;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getLinkName() {
        return linkName;
    }

    public void setLinkName(String linkName) {
        this.linkName = linkName;
    }

    public String getLinkIcon() {
        return linkIcon;
    }

    public void setLinkIcon(String linkIcon) {
        this.linkIcon = linkIcon;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }    

    
    
}
