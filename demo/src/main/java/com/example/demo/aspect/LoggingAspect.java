package com.example.demo.aspect;

import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(public * com.example.demo.service..*(..))")
    public void serviceMethods() {
    }

    @Before("serviceMethods()")
    public void logServiceMethodCall(JoinPoint joinPoint) {
        LOGGER.info("Calling service method: {}", joinPoint.getSignature().toShortString());
    }

    @After("serviceMethods()")
    public void logAfterServiceMethod(JoinPoint joinPoint) {
        LOGGER.info("Finished service method: {} with arguments: {}",
                joinPoint.getSignature().getName(), Arrays.deepToString(joinPoint.getArgs()));
    }
}
