package com.example.rate_limiter;

import java.security.Principal;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class RateLimiterConfig {
    
    @Bean
    public KeyResolver userKeyResolvePrincipal(){
        return exchange -> {
            System.out.println("🚨 [DEBUG] Gateway just called the custom userKeyResolvePrincipal!");
            
            return exchange.getPrincipal()
                .map(Principal::getName)
                .doOnNext(name -> {
                    System.out.println("✅ [DEBUG] Naman new Bucket Config: " + name);
                })
                .switchIfEmpty(Mono.defer(() -> {
                    System.out.println("⚠️ [DEBUG] Principal was empty! Defaulting to anonymous.");
                    return Mono.just("anonymous");
                }));
        };
    }
}