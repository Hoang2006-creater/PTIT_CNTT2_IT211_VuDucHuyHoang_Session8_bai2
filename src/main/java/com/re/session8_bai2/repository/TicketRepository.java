package com.re.session8_bai2.repository;

import com.re.session8_bai2.model.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    @Query("SELECT (COUNT(t) > 0) FROM Ticket t JOIN Flight f ON t.flightId = f.id " +
            "WHERE t.id = :ticketId AND f.departureTime < :limitTime")
    boolean isFlightWithin24Hours(@Param("ticketId") Long ticketId, @Param("limitTime") LocalDateTime limitTime);
}