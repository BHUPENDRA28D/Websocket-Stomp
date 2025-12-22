package com.example.ClientSocketService.DTO;

import com.example.ClientSocketService.ExactLocation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RideRquestDTO {

    private Long passengerId;

/*    private ExactLocation startLocation;
    private ExactLocation endLocation;*/

    private List<Long> driverIds;
    private Long bookingId;
}
