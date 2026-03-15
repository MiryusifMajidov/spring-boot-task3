package org.example.demo3_docker.service;

import org.example.demo3_docker.dto.CardRequestDTO;
import org.example.demo3_docker.model.Card;
import org.example.demo3_docker.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Slf4j
@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public void createCard(CardRequestDTO request) {
        Card card = new Card(
                null,
                request.getHolderName(),
                request.getPan(),
                request.getCvv(),
                request.getExpiryDate(),
                request.getBalance(),
                "ACTIVE"
        );
        cardRepository.save(card);
        log.info("Card yaradıldı: {}", request.getPan());
    }

    public void blockCard(Long id) {
        cardRepository.updateStatus(id, "BLOCKED");
        log.info("Card bloklandı: {}", id);
    }

    public void unblockCard(Long id) {
        cardRepository.updateStatus(id, "ACTIVE");
        log.info("Card blokdan çıxarıldı: {}", id);
    }

    public void updateExpiryDate(Long id, LocalDate expiryDate) {
        cardRepository.updateExpiryDate(id, expiryDate);
        log.info("Card expiry date yeniləndi: {}", id);
    }

    public void increaseBalance(Long id, BigDecimal amount) {
        cardRepository.increaseBalance(id, amount);
        log.info("Card balansı artırıldı: {}", id);
    }
}
