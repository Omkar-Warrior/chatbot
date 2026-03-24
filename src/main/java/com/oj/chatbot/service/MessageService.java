package com.oj.chatbot.service;

import com.oj.chatbot.entity.Message;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    private List<Message> messageList= new ArrayList<>();

    public Message processMessage(Message message){
        String msg=message.getMessage();
        String reply;
        if(msg.equalsIgnoreCase("hi")){
            reply="Hello";
        } else if (msg.equalsIgnoreCase("bye")) {
            reply="GoodBye";
        }

        else {
            reply="I dont Understant this Message";
        }
        message.setReply(reply);
        messageList.add(message);
        System.out.println("Incoming "+msg);

        return message;
    }

    public List<Message> getAllMessages(){
        return messageList;
    }
}
