package com.mazThinker.chat.chat;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    //to define the url of the endpoint
    @MessageMapping("/chat.sendMessage")
    //a path to the broker
    @SendTo("/topic/public")
    public ChatMessage  sendMessage( @Payload ChatMessage chatMessage){
            return chatMessage;

    }


    //to define the url of the endpoint
    @MessageMapping("/chat.addUser")
    //a path to the broker
    @SendTo("/topic/public")
    public ChatMessage addUser(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor){
        headerAccessor.getSessionAttributes().put("username",chatMessage.getSender());
        return chatMessage;
    }
}
