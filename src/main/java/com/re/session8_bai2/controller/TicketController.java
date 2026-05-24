package com.re.session8_bai2.controller;

import com.re.session8_bai2.model.dto.BookTicketRequest;
import com.re.session8_bai2.model.entity.Ticket;
import com.re.session8_bai2.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
@Validated
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<?> bookTicket(@Valid @RequestBody BookTicketRequest request) {
        Ticket ticket = ticketService.bookTicket(request.getFlightNumber(), request.getPassengerName());
        return ResponseEntity.ok(ticket);
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<String> cancelTicket(@PathVariable Long ticketId) {
        ticketService.cancelTicket(ticketId);
        return ResponseEntity.ok("Hủy vé máy bay thành công!");
    }
}