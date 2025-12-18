package com.example.message.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.message.repo.MessageRepository;
import com.example.message.service.MessageService;
import com.example.message.entity.Message;

@Service
public class MessageServiceImpl implements MessageService {
    @Autowired
    private MessageRepository messageRepository;

    @Override
    public void saveMessage(String msg) {
        Message message = new Message(msg);
         messageRepository.save(message);
    }

    @Override
    public List<String> getMessages() {
        return messageRepository.findAll().stream().map(o -> o.getMessage()).toList();
    }

}
