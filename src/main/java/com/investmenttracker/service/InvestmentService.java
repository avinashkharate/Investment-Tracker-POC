package com.investmenttracker.service;

import com.investmenttracker.dto.InvestmentRequest;
import com.investmenttracker.dto.InvestmentResponse;
import com.investmenttracker.entity.Investment;
import com.investmenttracker.entity.Portfolio;
import com.investmenttracker.repository.InvestmentRepository;
import com.investmenttracker.repository.PortfolioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class InvestmentService {

    private final InvestmentRepository investmentRepository;
    private final PortfolioRepository portfolioRepository;

    /**
     * Adds a new stock to the specified portfolio.
     */
    @Transactional
    public InvestmentResponse addStock(Long portfolioId, InvestmentRequest request) {
        log.info("Adding stock '{}' to portfolio {}", request.symbol(), portfolioId);

        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Portfolio not found with id: " + portfolioId));

        Investment investment = Investment.builder()
                .portfolio(portfolio)
                .symbol(request.symbol().toUpperCase())
                .name(request.name())
                .quantity(request.quantity())
                .purchasePrice(request.purchasePrice())
                .purchaseDate(request.purchaseDate())
                .investmentType(request.investmentType())
                .build();

        Investment saved = investmentRepository.save(investment);
        log.info("Stock '{}' added with id {}", saved.getSymbol(), saved.getId());
        return toResponse(saved);
    }

    /**
     * Retrieves all stocks belonging to the specified portfolio.
     */
    @Transactional(readOnly = true)
    public List<InvestmentResponse> getAllStocks(Long portfolioId) {
        log.info("Fetching all stocks for portfolio {}", portfolioId);

        if (!portfolioRepository.existsById(portfolioId)) {
            throw new EntityNotFoundException("Portfolio not found with id: " + portfolioId);
        }

        return investmentRepository.findByPortfolioId(portfolioId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ── private helpers ───────────────────────────────────────────────────────

    private InvestmentResponse toResponse(Investment i) {
        return new InvestmentResponse(
                i.getId(),
                i.getPortfolio().getId(),
                i.getSymbol(),
                i.getName(),
                i.getQuantity(),
                i.getPurchasePrice(),
                i.getPurchaseDate(),
                i.getInvestmentType(),
                i.getCreatedAt()
        );
    }
}
