package com.essentiallyaipriavtelimitedproject.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DTORequest {
    private Long id;
    private Long userId;
    private String stockSymbol;
    private BigDecimal quantity;
}
