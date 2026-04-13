package com.investmenttracker.dto;

import com.investmenttracker.entity.InvestmentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Request payload for adding a stock to a portfolio.
 */
public record InvestmentRequest(

        @NotBlank(message = "Symbol is required")
        String symbol,

        @NotBlank(message = "Name is required")
        String name,

        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be positive")
        BigDecimal quantity,

        @NotNull(message = "Purchase price is required")
        @Positive(message = "Purchase price must be positive")
        BigDecimal purchasePrice,

        @NotNull(message = "Purchase date is required")
        LocalDate purchaseDate,

        @NotNull(message = "Investment type is required")
        InvestmentType investmentType
) {}
