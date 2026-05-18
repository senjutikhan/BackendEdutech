package com.edtech.EdutechApp.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edtech.EdutechApp.Models.Widgets;
import com.edtech.EdutechApp.Repositories.WidgetRepo;

@Service
public class WidgetService
{
    @Autowired
    private WidgetRepo widgetRepo;   

    public List<Widgets> findallWidgets()
    {
        List<Widgets> widgets = widgetRepo.findAll();
        if(widgets!=null)
        {
            return widgets;
        }
        return null;
    }
}
