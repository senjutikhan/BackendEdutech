package com.edtech.EdutechApp.Controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("")
@CrossOrigin(origins = "http://localhost:4200")
public class MainController 
{
    private String [] ALLOWED_URLS = {"/home","/about"};

    @GetMapping("/{path:[^\\.]*}")
    public String errorPath(HttpServletRequest request)
    {
        String requested_path=request.getRequestURI();
        if(isAllowed(requested_path))
        {
            return requested_path;
        }
        else 
        {
            return "Requested Url Does not exist";
        }
    }

    @GetMapping("/home")
    public String home()
    {
        return "this is home";
    }

    @GetMapping("/about")
    public String about()
    {
        return "this is about";
    }

    private boolean isAllowed(String path)
    {
        for(String curr_url:ALLOWED_URLS)
        {
            if(path.equals(curr_url))
            {
                return true;
            }
        }
        return false;
    }
}
