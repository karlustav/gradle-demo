package com.karlustav.assessment.core.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MethodEntryLoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(MethodEntryLoggingAspect.class);

    @Before("execution(* com.karlustav.assessment.core..*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        log.info("entering method {}", joinPoint.getSignature().toShortString());
    }
}
