package com.edtech.EdutechApp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edtech.EdutechApp.Models.ExternalLink;

import com.edtech.EdutechApp.Services.ExternalLinkService;
import com.edtech.EdutechApp.Services.StudentService;
import java.util.List;;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("")
public class LinkController 
{
    @Autowired
    ExternalLinkService eLinkService;
    
    @Autowired
    StudentService studentService;

    @PostMapping("/add-link")
    public ResponseEntity<ExternalLink> addLink(@RequestBody ExternalLink link)
    {
        if(link==null)
        {
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(eLinkService.addLink(link));
    }

    @GetMapping("/get-links")
    public ResponseEntity<List<ExternalLink>>getLinks(@RequestParam(name = "student_id") Long student_id)
    {
        return ResponseEntity.ok(eLinkService.getLinkById(student_id));
    }
}
