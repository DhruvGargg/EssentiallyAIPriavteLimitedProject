package com.essentiallyaipriavtelimitedproject.controller;

import com.essentiallyaipriavtelimitedproject.dto.DTORequest;
import com.essentiallyaipriavtelimitedproject.dto.DTOResponse;
import com.essentiallyaipriavtelimitedproject.entity.EntityReward;
import com.essentiallyaipriavtelimitedproject.service.ServicePortfolio;
import com.essentiallyaipriavtelimitedproject.service.ServiceReward;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class ControllerReward {

    private final ServiceReward serviceReward;
    private final ServicePortfolio servicePortfolio;

    @RestController
    public class test {
        @GetMapping("/")
        public String test() {
            return "Running...";
        }
    }


    @PostMapping("/reward")
    public EntityReward rewardUser(@RequestBody DTORequest request) {
        return serviceReward.rewardUser(request);
    }

    @GetMapping("/today-stocks/{userId}")
    public List<EntityReward> getTodayStocks(@PathVariable Long userId) {
        return servicePortfolio.getTodayRewards(userId);
    }

    @GetMapping("/historical-inr/{userId}")
    public Map<LocalDate, BigDecimal> getHistoricalValue(@PathVariable Long userId) {
        return servicePortfolio.getPastValue(userId);
    }

    @GetMapping("/stats/{userId}")
    public DTOResponse getStats(@PathVariable Long userId) {
        return servicePortfolio.getStats(userId);
    }

    @GetMapping("/portfolio/{userId}")
    public DTOResponse getPortfolio(@PathVariable Long userId) {
        return servicePortfolio.getStats(userId);
    }
}
