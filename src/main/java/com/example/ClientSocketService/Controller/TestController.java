package com.example.ClientSocketService.Controller;

import com.example.ClientSocketService.DTO.ChatRequest;
import com.example.ClientSocketService.DTO.ChatResponse;
import com.example.ClientSocketService.DTO.TestRequest;
import com.example.ClientSocketService.DTO.TestResponse;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;

@Controller
public class TestController {


    private final SimpMessagingTemplate simpMessagingTemplate;

    public TestController(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @MessageMapping("/ping")
    @SendTo("/topic/ping")
    public TestResponse  pingChek(TestRequest message){
        System.out.println("\n\n\nRecived masseage from the client\n\n\n"+message.getData());

        return new TestResponse().builder().data("Recived").build();
    }




/*    // Here server send msg to client automatically without the request of client in every time ->according to scheduled time. -- used in live match score etc.

    @Scheduled(fixedDelay = 2000)
    public void sendPreodicMessage(){
        System.out.println("\nDelayed msg send to the client!! \n\n");

        simpMessagingTemplate.convertAndSend("/topic/scheduled","Periodic msg sent ! "+System.currentTimeMillis());
    }*/

   /*

   // This chat is brodcast to everyOne.
   @MessageMapping("/chat")
    @SendTo("/topic/message")
    public ChatResponse chatMessage(ChatRequest chatRequest){

        return ChatResponse.builder()
                .name(chatRequest.getName())
                .timeStamp(" "+System.currentTimeMillis())
                .message(chatRequest.getMessage())
                .build();


    }*/


    // chat done one on one with room id
/*
    @MessageMapping("/chat/{room}")
//    @SendTo("/topic/message/{room}")
    public void  chatMessage(@DestinationVariable String room, ChatRequest request) {
        ChatResponse response= ChatResponse.builder()
                .name(request.getName())
                .message(request.getMessage())
                .timeStamp("" + System.currentTimeMillis())
                .build();

            // 🔥 Dynamic destination
            simpMessagingTemplate.convertAndSend(
                    "/topic/message/" + room,
                    response
            );
    }*/


    @MessageMapping("/privateChat/{room}/{userId}")
    @SendTo("/topic/privateMessage/{room}/{userId")
    public void  chatMessage(@DestinationVariable String room, @DestinationVariable String userId, ChatRequest request) {
        ChatResponse response = ChatResponse.builder()
                .name(request.getName())
                .message(request.getMessage())
                .timeStamp("" + System.currentTimeMillis())
                .build();

        // 🔥 Dynamic destination
        simpMessagingTemplate.convertAndSendToUser(
                userId,
                "/queue/privateMessage/" + room,
                response
        );
    }
}
