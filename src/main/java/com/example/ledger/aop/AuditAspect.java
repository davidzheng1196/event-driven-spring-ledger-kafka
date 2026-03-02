package com.example.ledger.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Order(20)
public class AuditAspect {

    private static final Logger log = LoggerFactory.getLogger(AuditAspect.class);
    private final ActorResolver actorResolver;

    public AuditAspect(ActorResolver actorResolver) {
        this.actorResolver = actorResolver;
    }

    @AfterReturning(value = "@annotation(audited)", returning = "retVal")
    public void afterSuccess(JoinPoint jp, Audited audited, Object retVal) {
        log.info("AUDIT action={} actor={} method={} args={} result={}",
                audited.action(),
                actorResolver.currentActor(),
                jp.getSignature().toShortString(),
                Arrays.toString(jp.getArgs()),
                safe(retVal));
    }

    @AfterThrowing(value = "@annotation(audited)", throwing = "ex")
    public void afterFailure(JoinPoint jp, Audited audited, Throwable ex) {
        log.warn("AUDIT_FAIL action={} actor={} method={} args={} exType={} exMsg={}",
                audited.action(),
                actorResolver.currentActor(),
                jp.getSignature().toShortString(),
                Arrays.toString(jp.getArgs()),
                ex.getClass().getSimpleName(),
                ex.getMessage());
    }

    private String safe(Object v) {
        if (v == null) return "null";
        String s = String.valueOf(v);
        return s.length() > 200 ? s.substring(0, 200) + "...(truncated)" : s;
    }
}