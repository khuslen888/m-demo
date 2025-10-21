package com.example.demo.service;

import com.example.demo.entity.base.MResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Slf4j
@Service
public class RewardPointService {

    public enum CustomerType {
        NORMAL, SILVER, GOLD
    }

    /**
     * Calculates reward points based on:
     * - NORMAL: 1 point per ₮1000
     * - SILVER: 1.5 points per ₮1000
     * - GOLD: 2 points per ₮1000
     * - +20% bonus on weekends
     */
    public MResponse<BigDecimal> calculatePoints(BigDecimal amount, CustomerType type, LocalDate date) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        BigDecimal baseRate = BigDecimal.ZERO;
        switch (type) {
            case NORMAL:
                baseRate = BigDecimal.valueOf(0.001);
                break;
            case SILVER:
                baseRate = BigDecimal.valueOf(0.0015);
                break;
            case GOLD:
                baseRate = BigDecimal.valueOf(0.002);
                break;
        }

        BigDecimal points = amount.multiply(baseRate);

        if (isWeekend(date)) {
            BigDecimal bonusMultiplier = BigDecimal.valueOf(1.2);
            points = points.add(bonusMultiplier);
        }

        return MResponse.bb(points.setScale(2, RoundingMode.HALF_UP));
    }

    private boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY ||
                date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }
}
