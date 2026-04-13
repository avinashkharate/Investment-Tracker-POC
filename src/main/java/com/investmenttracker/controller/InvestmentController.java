package com.investmenttracker.controller;

import com.investmenttracker.dto.InvestmentRequest;
import com.investmenttracker.dto.InvestmentResponse;
import com.investmenttracker.service.InvestmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/portfolios/{portfolioId}/stocks")
@RequiredArgsConstructor
@Tag(name = "Investments", description = "Manage stocks inside a portfolio")
public class InvestmentController {

    private final InvestmentService investmentService;

    /**
     * POST /api/portfolios/{portfolioId}/stocks
     * Add a new stock to the given portfolio.
     */
    @PostMapping
    @Operation(summary = "Add a stock to a portfolio")
    public ResponseEntity<InvestmentResponse> addStock(
            @PathVariable Long portfolioId,
            @Valid @RequestBody InvestmentRequest request) {

        InvestmentResponse response = investmentService.addStock(portfolioId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/portfolios/{portfolioId}/stocks
     * Retrieve all stocks in the given portfolio.
     */
    @GetMapping
    @Operation(summary = "Get all stocks in a portfolio")
    public ResponseEntity<List<InvestmentResponse>> getAllStocks(
            @PathVariable Long portfolioId) {

        return ResponseEntity.ok(investmentService.getAllStocks(portfolioId));
    }

    // ── Exception handlers (scoped to this controller) ────────────────────────

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }
}
