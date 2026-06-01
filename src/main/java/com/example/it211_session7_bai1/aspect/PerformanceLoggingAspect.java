package com.example.it211_session7_bai1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {

    @Pointcut("execution(* com.bank.digital.transaction.service.*.*(..))")
    public void serviceLayerMethods() {
        // Pointcut marker — không cần thân hàm
    }

    @Around("serviceLayerMethods()")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        String methodName = joinPoint.getSignature().getName();
        String className  = joinPoint.getTarget().getClass().getSimpleName();

        long startTime = System.currentTimeMillis();

        Object result;
        try {
            result = joinPoint.proceed();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            System.out.printf("LOG: [%s.%s] chạy trong %d ms%n",
                    className, methodName, executionTime);
        }

        return result;
    }
}