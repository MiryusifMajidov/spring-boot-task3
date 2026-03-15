package org.example.demo3_docker.dto;


import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
public class CardRequestDTO {
    private String holderName;
    private String pan;
    private String cvv;
    private LocalDate expiryDate;
    private BigDecimal balance;
}