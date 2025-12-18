package com.example.message.service;

import java.util.List;


public interface MessageService {

    public void saveMessage(String msg);

    public List<String> getMessages();
}
