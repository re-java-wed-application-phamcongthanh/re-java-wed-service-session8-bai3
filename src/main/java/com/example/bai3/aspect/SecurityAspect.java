package com.example.bai3.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
public class SecurityAspect {

    @Before("@annotation(com.example.bai3.annotation.RequireOtp)")
    public void checkOtp() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String otp = request.getHeader("X-OTP");
        if (!"123456".equals(otp)) {
            throw new SecurityException("Invalid OTP. Transaction denied.");
        }
    }

    @Before("@annotation(com.example.bai3.annotation.RequireManagerApproval)")
    public void checkManagerApproval() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String role = request.getHeader("X-Role");
        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityException("Access Denied. Manager approval required for this operation.");
        }
    }
}
