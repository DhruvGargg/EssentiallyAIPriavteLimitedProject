package com.essentiallyaipriavtelimitedproject.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Random;

@Service
public class ServiceStockPrice {
    public BigDecimal getCurrentPrice(String stockSymbol) {
        return BigDecimal.valueOf(100.00);
    }
}
