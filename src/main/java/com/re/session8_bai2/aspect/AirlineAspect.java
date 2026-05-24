package com.re.session8_bai2.aspect;

import com.re.session8_bai2.model.entity.ErrorLog;
import com.re.session8_bai2.repository.ErrorLogRepository;
import com.re.session8_bai2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class AirlineAspect {

    private final TicketRepository ticketRepository;
    private final ErrorLogRepository errorLogRepository;

    @Around("execution(* com.re.session8_bai2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        if (args.length >= 2 && args[1] instanceof String rawName) {
            String sanitizedName = rawName.trim().replaceAll("\\s+", " ").toUpperCase();
            args[1] = sanitizedName;
        }

        return joinPoint.proceed(args);
    }

    @Before("execution(* com.re.session8_bai2.service.TicketService.cancelTicket(..)) && args(ticketId)")
    public void enforceCancelRule(Long ticketId) {
        LocalDateTime limitTime = LocalDateTime.now().plusHours(24);

        boolean isTooLate = ticketRepository.isFlightWithin24Hours(ticketId, limitTime);
        if (isTooLate) {
            throw new RuntimeException("Hủy vé thất bại: Không được phép hủy vé trong vòng 24 giờ trước khi chuyến bay khởi hành!");
        }
    }

    @AfterThrowing(pointcut = "execution(* com.re.session8_bai2.service.TicketService.*(..))", throwing = "exception")
    public void logServiceFailure(JoinPoint joinPoint, Throwable exception) {
        ErrorLog log = new ErrorLog();
        log.setTimestamp(LocalDateTime.now());
        log.setMethodName(joinPoint.getSignature().getName());
        log.setExceptionMessage(exception.getMessage());

        errorLogRepository.save(log);
    }
}