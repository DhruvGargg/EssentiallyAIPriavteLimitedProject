package com.essentiallyaipriavtelimitedproject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class EntityReward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String stockSymbol;

    @Column(precision = 10, scale = 2)
    private BigDecimal quantity;

    private LocalDateTime rewardDate;
}
