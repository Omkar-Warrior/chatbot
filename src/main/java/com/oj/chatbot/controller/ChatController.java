package com.oj.chatbot.controller;


import com.oj.chatbot.entity.Message;
import com.oj.chatbot.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/webhook")
public class ChatController {

    @Autowired
    private MessageService messageService;

    @PostMapping
    public ResponseEntity<Message> reciveMessage(@RequestBody Message message){
        Message response= messageService.processMessage(message);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<List<Message>> getAllMessage(){
        return ResponseEntity.ok(messageService.getAllMessages());
    }

}
