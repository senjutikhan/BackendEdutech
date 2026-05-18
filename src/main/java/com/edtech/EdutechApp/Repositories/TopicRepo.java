package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edtech.EdutechApp.Models.Topic;

@Repository
public interface TopicRepo extends JpaRepository<Topic,Long>
{

}
