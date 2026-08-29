package com.hnkharade.harshad.aopApp.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ValidationAspect {

    @Pointcut("execution(* com.hnkharade.harshad.aopApp.service.impl.*.*(..))")
    public void allServiceMethodsPointCut() {}

    @Around("allServiceMethodsPointCut()")
    public Object validateOrderId(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object[] args = proceedingJoinPoint.getArgs();

        Long orderId = (Long) args[0];

        if(orderId > 0) {
            return proceedingJoinPoint.proceed();
        }

        return "cannot called with negative orderId: " + orderId;
    }
}
