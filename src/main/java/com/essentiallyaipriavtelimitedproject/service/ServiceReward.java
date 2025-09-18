package com.essentiallyaipriavtelimitedproject.service;

import com.essentiallyaipriavtelimitedproject.dto.DTORequest;
import com.essentiallyaipriavtelimitedproject.entity.EntityLedger;
import com.essentiallyaipriavtelimitedproject.entity.EntityReward;
import com.essentiallyaipriavtelimitedproject.repository.RepositoryLedger;
import com.essentiallyaipriavtelimitedproject.repository.RepositoryReward;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ServiceReward {

    private final RepositoryReward repositoryReward;
    private final RepositoryLedger repositoryLedger;
    private final ServiceStockPrice serviceStockPrice;

    public EntityReward rewardUser(DTORequest request) {
        // Save reward
        EntityReward reward = new EntityReward();
        reward.setUserId(request.getUserId());
        reward.setStockSymbol(request.getStockSymbol());
        reward.setQuantity(request.getQuantity());
        reward.setRewardDate(LocalDateTime.now());

        EntityReward savedReward = repositoryReward.save(reward);

        // Calculate INR outflow and fees
        BigDecimal stockPrice = serviceStockPrice.getCurrentPrice(request.getStockSymbol());
        BigDecimal inrOutflow = stockPrice.multiply(request.getQuantity());
        BigDecimal fees = inrOutflow.multiply(BigDecimal.valueOf(0.01)); // 1% brokerage

        // Save ledger entry
        EntityLedger ledger = new EntityLedger(
                null,
                savedReward.getId(),
                request.getStockSymbol(),
                request.getQuantity(),
                stockPrice,
                inrOutflow.add(fees),
                LocalDateTime.now()
        );
        repositoryLedger.save(ledger);

        return savedReward;
    }
}
