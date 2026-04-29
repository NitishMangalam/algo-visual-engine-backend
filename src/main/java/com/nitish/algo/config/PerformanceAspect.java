package com.nitish.algo.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);

    // This method runs "Around" any method that has our annotation
    @Around("@annotation(com.nitish.algo.model.TrackExecutionTime)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        // This line actually runs your algorithm (Trie, Graph, or DP)
        Object proceed = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;

        logger.info("METHOD: {} | EXECUTION TIME: {}ms",
                joinPoint.getSignature().getName(),
                executionTime);

        return proceed;
    }
}