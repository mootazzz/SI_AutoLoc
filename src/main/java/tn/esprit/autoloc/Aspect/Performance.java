package tn.esprit.autoloc.Aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class Performance {

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object profile(ProceedingJoinPoint pjp) throws Throwable {

        long start = System.currentTimeMillis();

        Object obj = pjp.proceed();

        long elapsedTime = System.currentTimeMillis() - start;

        System.out.println("Method execution time: " + elapsedTime + " milliseconds.");

        return obj;
    }
}