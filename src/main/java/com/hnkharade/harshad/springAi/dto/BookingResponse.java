package com.hnkharade.harshad.springAi.dto;


import com.hnkharade.harshad.springAi.entity.BookingStatus;

import java.time.Instant;

public record BookingResponse(Long id, String destination, Instant departureTime, BookingStatus status) {}