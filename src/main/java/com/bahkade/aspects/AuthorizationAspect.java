package com.bahkade.aspects;

import com.bahkade.service.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.nio.file.AccessDeniedException;

@Component
@Aspect
@EnableAspectJAutoProxy
public class AuthorizationAspect {

    @Around(value = "@annotation(securedByAspect)", argNames = "joinPoint,securedByAspect")
    public Object authorize(ProceedingJoinPoint joinPoint, SecuredByAspect securedByAspect) throws Throwable {
        String[] roles = securedByAspect.roles();
        boolean authenticated = false;
        for (String role : roles) {
            if (SecurityContext.hasRole(role)) {
                authenticated = true;
                break;
            }
        }
        if (authenticated) {
            return joinPoint.proceed();
        }
        throw new AccessDeniedException("Access denied");
    }
}
