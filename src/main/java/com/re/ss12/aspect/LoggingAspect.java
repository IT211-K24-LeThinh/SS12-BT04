package com.re.ss12.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.re.ss12.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("Method called: {}, args: {}", methodName, java.util.Arrays.toString(args));
    }

    @AfterThrowing(pointcut = "execution(* com.re.ss12.service.*.*(..))", throwing = "ex")
    public void logAfterThrowingService(JoinPoint joinPoint, Exception ex) {
        log.warn("Exception in service method: {} - {}", joinPoint.getSignature().getName(), ex.getMessage());
    }

    @Around("execution(* com.re.ss12.controller.*.*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis() - start;
        log.info("Execution time: {} - {} ms", joinPoint.getSignature().getName(), elapsed);
        return result;
    }
}
