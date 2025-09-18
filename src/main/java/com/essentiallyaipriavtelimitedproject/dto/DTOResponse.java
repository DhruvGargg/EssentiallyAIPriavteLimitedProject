package com.essentiallyaipriavtelimitedproject.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DTOResponse {
    private Map<String, BigDecimal> totalSharesToday;
    private BigDecimal currentValue;
}
