package com.example.ClientSocketService.Controller;

import com.example.ClientSocketService.DTO.RideResponseDTO;
import com.example.ClientSocketService.DTO.RideRquestDTO;
import com.example.ClientSocketService.DTO.TestRequest;
import com.example.ClientSocketService.DTO.TestResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/socket")
@Slf4j
public class DriverRequestController {

    private  final SimpMessagingTemplate messagingTemplate;

    public DriverRequestController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping("/newRide")
    public ResponseEntity<?> raisRideRequest(@RequestBody RideRquestDTO requestDTO){
        sendDriversnewrideRequest(requestDTO);
        System.out.println("Requset controller!");
        return  new
                ResponseEntity<>(HttpStatus.OK);
    }


    public void sendDriversnewrideRequest(RideRquestDTO rquestDTO){
        System.out.println("\nRider Request websocket!! \n\n");
        //TODO: Ideally the req should go to nearby drivers.

        messagingTemplate.convertAndSend("/topic/rideRequest",rquestDTO);
    }


    @MessageMapping("/rideResponse")
    public void  rideResponseHandler(RideResponseDTO rideResponseDTO){
        System.out.println("\n"+rideResponseDTO.getResponse());

    }
}
