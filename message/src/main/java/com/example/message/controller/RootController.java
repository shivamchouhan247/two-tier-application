package com.example.message.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.message.entity.Message;
import com.example.message.service.MessageService;

@Controller
public class RootController {
    @Autowired
    private MessageService messageService;

    @RequestMapping("/home")
    public String getHomePage(Model model) {
        return "home";
    }

    @RequestMapping("/message")
    public String requestMethodName(@RequestParam(value = "message") String message, Model model) {
        messageService.saveMessage(message);
        model.addAttribute("messages", messageService.getMessages());
        return "home";
    }

}
