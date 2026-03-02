package com.example.ledger.service;

import com.example.ledger.aop.Audited;
import com.example.ledger.aop.Timed;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    @Timed(value = "simulateWork", warnOverMs = 100)
    @Audited(action = "TEST_WORK")
    public String doWork() {
        try {
            Thread.sleep(150); // simulate delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread interrupted during doWork()", e);
        }

        return "done";
    }
}