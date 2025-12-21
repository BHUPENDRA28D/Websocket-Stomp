package com.example.ClientSocketService.Controller;

import com.example.ClientSocketService.DTO.RideRquestDTO;
import com.example.ClientSocketService.DTO.TestRequest;
import com.example.ClientSocketService.DTO.TestResponse;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/socket")
public class DriverRequestController {

    private  final SimpMessagingTemplate messagingTemplate;

    public DriverRequestController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @GetMapping("/newRide")
    public void raisRideRequest(@RequestBody RideRquestDTO requestDTO){
        sendDriversnewrideRequest(requestDTO);
    }


    public void sendDriversnewrideRequest(RideRquestDTO rideRquestDTO){
        System.out.println("\nRider Request websocket!! \n\n");

        messagingTemplate.convertAndSend("/topic/rideRequest",rideRquestDTO);
    }



}
