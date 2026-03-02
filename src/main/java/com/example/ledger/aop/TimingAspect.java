package com.example.ledger.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(10)
public class TimingAspect {

    private static final Logger log =
            LoggerFactory.getLogger(TimingAspect.class);

    @Around("@annotation(timed)")
    public Object around(ProceedingJoinPoint pjp, Timed timed) throws Throwable {

        long start = System.nanoTime();
        boolean success = false;

        try {
            Object result = pjp.proceed();
            success = true;
            return result;
        } finally {
            long durationMs =
                    (System.nanoTime() - start) / 1_000_000;

            String label = timed.value().isBlank()
                    ? pjp.getSignature().toShortString()
                    : timed.value();

            if (durationMs >= timed.warnOverMs()) {
                log.warn("SLOW_CALL label={} durationMs={} success={}",
                        label, durationMs, success);
            } else {
                log.info("TIMED label={} durationMs={} success={}",
                        label, durationMs, success);
            }
        }
    }
}