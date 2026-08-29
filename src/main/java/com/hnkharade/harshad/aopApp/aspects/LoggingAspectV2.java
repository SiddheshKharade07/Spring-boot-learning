package com.hnkharade.harshad.aopApp.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspectV2 {

    @Before("allServiceMethodsPointCut()")
    public void beforeServiceMethodCalls(JoinPoint joinPoint) {
        log.info("before advice method call: {}", joinPoint.getSignature());
    }

    @After("allServiceMethodsPointCut()")
    public void afterServiceMethodCalls(JoinPoint joinPoint) {
        log.info("after advice method call: {}", joinPoint.getSignature());
    }

    @AfterReturning(value = "allServiceMethodsPointCut()", returning = "returnedObj")
    public void afterReturningServiceMethodCalls(JoinPoint joinPoint, Object returnedObj) {
        log.info("afterReturning advice method call: {}", joinPoint.getSignature());
        log.info("afterReturning returned value: {}", returnedObj);
    }

    @AfterThrowing(value = "allServiceMethodsPointCut()")
    public void afterThrowingServiceMethodCalls(JoinPoint joinPoint) {
        log.info("afterThrowing advice method call: {}", joinPoint.getSignature());
    }

    @Around("allServiceMethodsPointCut()")
    public Object logExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Long startTime = System.currentTimeMillis();
        Object returnedValue = proceedingJoinPoint.proceed();
        Long endTime = System.currentTimeMillis();

        Long duration = endTime - startTime;

        log.info("time taken for {} is {}", proceedingJoinPoint.getSignature(), duration);
        return returnedValue;
    }

    @Pointcut("execution(* com.hnkharade.harshad.aopApp.service.impl.*.*(..))")
    public void allServiceMethodsPointCut() {}
}
