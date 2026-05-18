package com.edtech.EdutechApp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edtech.EdutechApp.Models.Topic;
import com.edtech.EdutechApp.Repositories.TopicRepo;

import java.util.List;

@Service
public class TopicService
{
    @Autowired 
    TopicRepo topicRepo;

    public Topic addTopic(Topic topic)
    {
        return topicRepo.save(topic);
    }

    public List<Topic> addTopics(List<Topic> topics)
    {
        return topicRepo.saveAll(topics);
    }
}
