package com.hnkharade.harshad.aopApp.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
//@Aspect
@Component
public class LoggingAspect {

//    @Before("execution(* orderPackage(..))")
    @Before("execution(* com.hnkharade.harshad.aopApp.service.impl.ShipmentServiceImpl.orderPackage(..))")
    public void beforeOrderPackage(JoinPoint joinPoint) {
        log.info("before orderPackage called from LoggingAspect: {}", joinPoint.getKind());
        log.info("before orderPackage called from LoggingAspect: {}", joinPoint.getSignature());
    }

    @Before("within(com.hnkharade.harshad.aopApp.service.impl.*)")
    public void beforeServiceImplCalls() {
        log.info("service impl calls");
    }

    @Before("myLoggingAndAopMethodPointCuts()")
    public void beforeMyLoggingAndAopMethodPointCuts() {
        log.info("before my logging annotation calls");
    }

    @After("myLoggingAndAopMethodPointCuts()")
    public void afterMyLoggingAndAopMethodPointCuts() {
        log.info("after my logging annotation calls");
    }

    @Pointcut("@annotation(com.hnkharade.harshad.aopApp.aspects.MyLogging) && within(com.hnkharade.harshad.aopApp..*)")
    public void myLoggingAndAopMethodPointCuts() {}
}
