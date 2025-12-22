package com.example.ClientSocketService.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RideResponseDTO {
    public  Boolean response;
    public  Long bookingId;
}
