package org.example.demo3_docker.controller;

import org.example.demo3_docker.dto.CardRequestDTO;
import org.example.demo3_docker.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping
    public void createCard(@RequestBody CardRequestDTO request) {
        cardService.createCard(request);
    }

    @PatchMapping("/{id}/block")
    public void blockCard(@PathVariable Long id) {
        cardService.blockCard(id);
    }

    @PatchMapping("/{id}/unblock")
    public void unblockCard(@PathVariable Long id) {
        cardService.unblockCard(id);
    }

    @PatchMapping("/{id}/expiry-date")
    public void updateExpiryDate(@PathVariable Long id, @RequestParam LocalDate expiryDate) {
        cardService.updateExpiryDate(id, expiryDate);
    }

    @PatchMapping("/{id}/balance")
    public void increaseBalance(@PathVariable Long id, @RequestParam BigDecimal amount) {
        cardService.increaseBalance(id, amount);
    }
}
