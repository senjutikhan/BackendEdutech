package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edtech.EdutechApp.Models.Widgets;

@Repository
public interface WidgetRepo extends JpaRepository<Widgets,Integer>
{
    
}
