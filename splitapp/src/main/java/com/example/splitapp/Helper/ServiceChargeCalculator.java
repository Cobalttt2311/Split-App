package com.example.splitapp.Helper;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class ServiceChargeCalculator {

    public BigDecimal calculatePercentage(String githubUsername) {
        if (githubUsername == null || githubUsername.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        String usernameLower = githubUsername.toLowerCase();
        int sum = 0;
        for (int i = 0; i < usernameLower.length(); i++) {
            sum += usernameLower.charAt(i);
        }
        
        int percent = sum % 10;
        return BigDecimal.valueOf(percent);
    }

    public BigDecimal calculateAmount(BigDecimal totalExpenses, BigDecimal percentage) {
        if (totalExpenses == null || percentage == null) {
            return BigDecimal.ZERO;
        }
        return totalExpenses.multiply(percentage)
                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
    }
}
