package com.re.session8_bai2.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tickets")
@Data
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;
    private Long flightId;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;
}
