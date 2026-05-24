package app.product.ex03.controller;

import app.product.ex03.model.dto.DomesticPaymentRequest;
import app.product.ex03.model.dto.InternationalPaymentRequest;
import app.product.ex03.model.dto.PaymentResponse;
import app.product.ex03.model.dto.RefundRequest;
import app.product.ex03.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<PaymentResponse> processDomesticPayment(
            @Valid @RequestBody DomesticPaymentRequest request) {
        log.info("Processing domestic payment: amount={}, currency={}", request.getAmount(), request.getCurrency());
        PaymentResponse response = paymentService.processDomesticPayment(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/international")
    public ResponseEntity<PaymentResponse> processInternationalPayment(
            @Valid @RequestBody InternationalPaymentRequest request) {
        log.info("Processing international payment: amount={}, currency={}", request.getAmount(), request.getCurrency());
        PaymentResponse response = paymentService.processInternationalPayment(request);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/refund")
    public ResponseEntity<PaymentResponse> processRefund(
            @Valid @RequestBody RefundRequest request) {
        log.info("Processing refund: transaction code={}, amount={}", request.getTransactionCode(), request.getAmount());
        PaymentResponse response = paymentService.processRefund(request);
        return ResponseEntity.ok(response);
    }
}

