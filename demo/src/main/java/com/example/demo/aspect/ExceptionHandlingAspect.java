package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(
            pointcut = "execution(* com.example.demo.service..*(..))",
            throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        LOGGER.error("Exception thrown by service method {}: {}",
                joinPoint.getSignature().toShortString(), exception.getMessage(), exception);
    }
}
