package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.repository.MessageRepository;
import java.util.List;

@Service
public class MessageService {
    private MessageRepository messageRepository;

    @Autowired
    MessageService(MessageRepository messageRepository)
    {
        this.messageRepository = messageRepository;
    }

    public Message createMessage(Message message){
        return messageRepository.saveAndFlush(message);
    }

    public List<Message> getAllMessages(){
        return messageRepository.findAll();
    }

    public Message getMessage(int id)
    {
        return messageRepository.findById(id).get();
    }
}
