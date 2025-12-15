package com.example.ClientSocketService.Controller;

import com.example.ClientSocketService.DTO.TestRequest;
import com.example.ClientSocketService.DTO.TestResponse;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class TestController {

    @MessageMapping("/ping")
    @SendTo("/topic/ping")
    public TestResponse  pingChek(TestRequest message){


        return new TestResponse().builder().data("Recived").build();
    }
}
