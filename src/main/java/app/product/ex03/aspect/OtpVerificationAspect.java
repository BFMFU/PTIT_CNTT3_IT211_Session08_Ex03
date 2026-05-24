package app.product.ex03.aspect;

import app.product.ex03.exception.OtpVerificationException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Aspect for OTP verification on methods annotated with @RequireOtp
 *
 * Intercepts methods using @annotation pointcut to check:
 * 1. X-OTP header presence
 * 2. OTP value matches the default OTP ("123456")
 *
 * If OTP verification fails, throws OtpVerificationException
 */
@Aspect
@Component
@Slf4j
public class OtpVerificationAspect {

    private static final String DEFAULT_OTP = "123456";
    private static final String OTP_HEADER = "X-OTP";

    /**
     * Pointcut using @annotation to intercept methods with @RequireOtp
     * Validates OTP from HTTP header before method execution
     * @param joinPoint the join point information
     */
    @Before("@annotation(app.product.ex03.annotation.RequireOtp)")
    public void verifyOtp(JoinPoint joinPoint) {
        log.info("OTP verification aspect triggered for method: {}", joinPoint.getSignature().getName());

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder
                .getRequestAttributes())
                .getRequest();

        String otp = request.getHeader(OTP_HEADER);

        if (otp == null || otp.trim().isEmpty()) {
            log.warn("OTP verification failed: X-OTP header is missing");
            throw new OtpVerificationException("OTP verification failed: X-OTP header is missing");
        }

        if (!otp.equals(DEFAULT_OTP)) {
            log.warn("OTP verification failed: Invalid OTP provided: {}", otp);
            throw new OtpVerificationException("OTP verification failed: Invalid OTP. Access denied.");
        }

        log.info("OTP verification successful");
    }
}

