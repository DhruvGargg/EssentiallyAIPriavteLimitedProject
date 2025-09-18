package com.essentiallyaipriavtelimitedproject.repository;

import com.essentiallyaipriavtelimitedproject.entity.EntityReward;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface RepositoryReward extends JpaRepository<EntityReward, Long> {
    List<EntityReward> findByUserIdAndRewardDateBetween(Long userId, LocalDateTime start, LocalDateTime end);
    List<EntityReward> findByUserId(Long userId);
}
