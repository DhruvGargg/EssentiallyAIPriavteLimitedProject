package com.essentiallyaipriavtelimitedproject.service;

import com.essentiallyaipriavtelimitedproject.dto.DTOResponse;
import com.essentiallyaipriavtelimitedproject.entity.EntityReward;
import com.essentiallyaipriavtelimitedproject.repository.RepositoryReward;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ServicePortfolio {

    private final RepositoryReward repositoryReward;
    private final ServiceStockPrice serviceStockPrice;

    public List<EntityReward> getTodayRewards(Long userId) {
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = LocalDateTime.now();
        return repositoryReward.findByUserIdAndRewardDateBetween(userId, start, end);
    }

    public Map<LocalDate, BigDecimal> getPastValue(Long userId) {
        List<EntityReward> rewards = repositoryReward.findByUserId(userId);
        Map<LocalDate, BigDecimal> history = new HashMap<>();

        for (EntityReward reward : rewards) {
            LocalDate date = reward.getRewardDate().toLocalDate();
            if (!date.equals(LocalDate.now())) {
                BigDecimal price = serviceStockPrice.getCurrentPrice(reward.getStockSymbol());
                history.merge(date, reward.getQuantity().multiply(price), BigDecimal::add);
            }
        }
        return history;
    }

    public DTOResponse getStats(Long userId) {
        List<EntityReward> allRewards = repositoryReward.findByUserId(userId);
        Map<String, BigDecimal> totalSharesToday = new HashMap<>();
        BigDecimal portfolioValue = BigDecimal.ZERO;
        LocalDate today = LocalDate.now();

        for (EntityReward reward : allRewards) {
            BigDecimal price = serviceStockPrice.getCurrentPrice(reward.getStockSymbol());
            portfolioValue = portfolioValue.add(reward.getQuantity().multiply(price));

            if (reward.getRewardDate().toLocalDate().equals(today)) {
                totalSharesToday.merge(reward.getStockSymbol(), reward.getQuantity(), BigDecimal::add);
            }
        }

        return new DTOResponse(totalSharesToday, portfolioValue);
    }
}
