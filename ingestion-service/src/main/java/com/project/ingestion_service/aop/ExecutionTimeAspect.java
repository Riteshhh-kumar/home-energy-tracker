package com.project.ingestion_service.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Aspect
@Slf4j
@Component
public class ExecutionTimeAspect {

    @Pointcut("execution(* com.project.device_service.controller.*.*(..))")
    public void controllerMethod(){}

    @Around("controllerMethod()")
    public Object measureExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long start = System.nanoTime();
        try {
            return proceedingJoinPoint.proceed();
        }
        finally {
            long end = System.nanoTime();
            long elapsedNs = end - start;
            long elapsedMs = TimeUnit.NANOSECONDS.toMillis(elapsedNs);
            String signature = proceedingJoinPoint.getSignature().toShortString();

            log.info("Controller method {} executed in {} ms",signature, elapsedMs);

        }
    }
}
