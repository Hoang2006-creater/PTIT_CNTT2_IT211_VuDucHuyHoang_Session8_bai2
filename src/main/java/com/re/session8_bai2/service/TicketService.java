package com.re.session8_bai2.service;

import com.re.session8_bai2.model.entity.Flight;
import com.re.session8_bai2.model.entity.Ticket;
import com.re.session8_bai2.model.entity.TicketStatus;
import com.re.session8_bai2.repository.FlightRepository;
import com.re.session8_bai2.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class TicketService {

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    public Ticket bookTicket(String flightNumber, String passengerName) {
        Flight flight = flightRepository.findByFlightNumber(flightNumber)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyến bay mã: " + flightNumber));

        int updatedRows = flightRepository.decreaseSeat(flight.getId());
        if (updatedRows == 0) {
            throw new RuntimeException("Chuyến bay đã hết ghế trống!");
        }

        Ticket ticket = new Ticket();
        ticket.setFlightId(flight.getId());
        ticket.setPassengerName(passengerName);
        ticket.setStatus(TicketStatus.BOOKED);

        return ticketRepository.save(ticket);
    }

    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vé hợp lệ với ID: " + ticketId));

        if (ticket.getStatus() == TicketStatus.CANCELED) {
            throw new RuntimeException("Vé này đã được hủy từ trước.");
        }

        ticket.setStatus(TicketStatus.CANCELED);
        ticketRepository.save(ticket);

        flightRepository.increaseSeat(ticket.getFlightId());
    }
}