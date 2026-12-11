package com.example.demo.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final long SLOW_METHOD_THRESHOLD_MS = 1_000;
    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* com.example.demo.service..*(..))")
    public Object measureServiceMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsedMs = (System.nanoTime() - startTime) / 1_000_000;
            String methodName = joinPoint.getSignature().toShortString();
            if (elapsedMs > SLOW_METHOD_THRESHOLD_MS) {
                LOGGER.warn("Slow service method {} took {} ms (threshold: {} ms)",
                        methodName, elapsedMs, SLOW_METHOD_THRESHOLD_MS);
            } else {
                LOGGER.info("Service method {} took {} ms", methodName, elapsedMs);
            }
        }
    }
}
