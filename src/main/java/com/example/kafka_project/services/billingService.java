package com.example.kafka_project.services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class billingService {
    Random random = new Random();
    private static final Logger logger = LoggerFactory.getLogger(billingService.class);
    public void calculateBill(int rentalId) {
        logger.info("Starting bill calculation for rental RNT-{}", rentalId);

        // simulate some real steps

        boolean taxIdMissing = random.nextInt(100) < 5; // 5% chance of failure
        if (taxIdMissing) {
            logger.error("Bill calculation failed for RNT-{}: missing customer tax ID", rentalId);
            return;
        }

        double amount = 200 + random.nextInt(800);
        logger.info("Invoice generated for RNT-{}: amount={} MAD", rentalId, amount);
    }
}
