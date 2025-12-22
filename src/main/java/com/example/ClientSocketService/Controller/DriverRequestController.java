package com.example.ClientSocketService.Controller;

import com.example.ClientSocketService.DTO.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@RestController
@RequestMapping("/api/socket")
@Slf4j
public class DriverRequestController {

    private final SimpMessagingTemplate messagingTemplate;

    private final RestTemplate restTemplate;

    public DriverRequestController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
        this.restTemplate = new RestTemplate();
    }

    @PostMapping("/newRide")
    @CrossOrigin(originPatterns = "*")
    public ResponseEntity<Boolean> raisRideRequest(@RequestBody RideRquestDTO requestDTO) {
        sendDriversnewrideRequest(requestDTO);
        return ResponseEntity.ok(true);
    }


    public synchronized void sendDriversnewrideRequest(RideRquestDTO rquestDTO) {
        System.out.println("\nRider Request websocket!! \n\n");
        //TODO: Ideally the req should go to nearby drivers.

        messagingTemplate.convertAndSend("/topic/rideRequest", rquestDTO);
    }


    @MessageMapping("/rideResponse/{userId}")
    public void rideResponseHandler(
            @DestinationVariable String userId,
            RideResponseDTO rideResponseDto) {

        System.out.println(
                "Response: " + rideResponseDto.getResponse() +
                        " DriverId: " + userId +
                        " BookingId: " + rideResponseDto.getBookingId()
        );

        UpdateBookingRequestDTO requestDto = UpdateBookingRequestDTO.builder()
                .driverId(Optional.of(Long.parseLong(userId)))
                .status("SCHEDULED")
                .build();

        restTemplate.postForEntity(
                "http://localhost:8089/api/v1/booking/" + rideResponseDto.getBookingId(),
                requestDto,
                UpdateBookingResponseDTO.class
        );
    }

}