package com.investmenttracker.dto;

import com.investmenttracker.entity.InvestmentType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Response payload returned for investment entries.
 */
public record InvestmentResponse(
        Long id,
        Long portfolioId,
        String symbol,
        String name,
        BigDecimal quantity,
        BigDecimal purchasePrice,
        LocalDate purchaseDate,
        InvestmentType investmentType,
        LocalDateTime createdAt
) {}
