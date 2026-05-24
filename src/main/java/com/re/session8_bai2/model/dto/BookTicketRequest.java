package com.re.session8_bai2.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookTicketRequest {
    @NotBlank(message = "Mã chuyến bay không được để trống")
    private String flightNumber;

    @NotBlank(message = "Tên hành khách không được để trống")
    private String passengerName;
}
