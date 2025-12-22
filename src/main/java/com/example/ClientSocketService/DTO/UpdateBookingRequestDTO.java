package com.example.ClientSocketService.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateBookingRequestDTO {

       private String status;
       private Optional<Long> driverId;
}
