package org.example.demo3_docker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class CardResponseDTO {
    private Long id;
    private String holderName;
    private String pan;
    private LocalDate expiryDate;
    private BigDecimal balance;
    private String status;
}
