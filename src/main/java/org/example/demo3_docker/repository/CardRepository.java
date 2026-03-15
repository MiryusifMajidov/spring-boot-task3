package org.example.demo3_docker.repository;

import org.example.demo3_docker.model.Card;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.math.BigDecimal;

@Repository
public class CardRepository {

    private final JdbcTemplate jdbcTemplate;

    public CardRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Card> cardRowMapper = (rs, rowNum) -> new Card(
            rs.getLong("id"),
            rs.getString("holder_name"),
            rs.getString("pan"),
            rs.getString("cvv"),
            rs.getObject("expiry_date", LocalDate.class),
            rs.getBigDecimal("balance"),
            rs.getString("status")
    );

    public void save(Card card) {
        jdbcTemplate.update(
                "INSERT INTO cards (holder_name, pan, cvv, expiry_date, balance, status) VALUES (?, ?, ?, ?, ?, ?)",
                card.getHolderName(), card.getPan(), card.getCvv(),
                card.getExpiryDate(), card.getBalance(), card.getStatus()
        );
    }

    public void updateStatus(Long id, String status) {
        jdbcTemplate.update("UPDATE cards SET status = ? WHERE id = ?", status, id);
    }

    public void updateExpiryDate(Long id, LocalDate expiryDate) {
        jdbcTemplate.update("UPDATE cards SET expiry_date = ? WHERE id = ?", expiryDate, id);
    }

    public void increaseBalance(Long id, BigDecimal amount) {
        jdbcTemplate.update("UPDATE cards SET balance = balance + ? WHERE id = ?", amount, id);
    }
}
