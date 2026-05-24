package app.product.ex03.aspect;

import app.product.ex03.exception.UnauthorizedException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;


@Aspect
@Component
@Slf4j
public class ManagerApprovalAspect {

    private static final String REQUIRED_ROLE = "MANAGER";
    private static final String ROLE_HEADER = "X-Role";


    @Before("@annotation(app.product.ex03.annotation.RequireManagerApproval)")
    public void verifyManagerApproval(JoinPoint joinPoint) {
        log.info("Manager approval aspect triggered for method: {}", joinPoint.getSignature().getName());

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder
                .getRequestAttributes())
                .getRequest();

        String role = request.getHeader(ROLE_HEADER);

        if (role == null || role.trim().isEmpty()) {
            log.warn("Manager approval failed: X-Role header is missing");
            throw new UnauthorizedException("Manager approval failed: X-Role header is missing");
        }

        if (!role.equals(REQUIRED_ROLE)) {
            log.warn("Manager approval failed: Insufficient privileges. Required role: {}, provided role: {}", REQUIRED_ROLE, role);
            throw new UnauthorizedException("Manager approval failed: Access denied. Only MANAGER role is allowed.");
        }

        log.info("Manager approval successful for role: {}", role);
    }
}

