package com.example.ledger.aop;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class HeaderActorResolver implements ActorResolver {

    private final HttpServletRequest request;

    public HeaderActorResolver(HttpServletRequest request) {
        this.request = request;
    }

    @Override
    public String currentActor() {
        String actor = request.getHeader("X-Actor");
        return (actor == null || actor.isBlank()) ? "unknown" : actor;
    }
}