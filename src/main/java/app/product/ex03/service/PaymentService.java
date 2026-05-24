package app.product.ex03.service;

import app.product.ex03.annotation.RequireManagerApproval;
import app.product.ex03.annotation.RequireOtp;
import app.product.ex03.model.dto.DomesticPaymentRequest;
import app.product.ex03.model.dto.InternationalPaymentRequest;
import app.product.ex03.model.dto.PaymentResponse;
import app.product.ex03.model.dto.RefundRequest;
import app.product.ex03.model.entity.Transaction;
import app.product.ex03.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {
    @Autowired
    private final TransactionRepository transactionRepository;

    public PaymentResponse processDomesticPayment(DomesticPaymentRequest request) {
        String transactionCode = "DOM-" + UUID.randomUUID().toString().substring(0, 8);

        Transaction transaction = Transaction.builder()
                .transactionCode(transactionCode)
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("DOMESTIC")
                .status("SUCCESS")
                .build();

        transactionRepository.save(transaction);

        return PaymentResponse.builder()
                .transactionCode(transactionCode)
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status("SUCCESS")
                .message("Domestic payment completed successfully")
                .build();
    }

    @RequireOtp
    public PaymentResponse processInternationalPayment(InternationalPaymentRequest request) {
        String transactionCode = "INT-" + UUID.randomUUID().toString().substring(0, 8);

        Transaction transaction = Transaction.builder()
                .transactionCode(transactionCode)
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("INTERNATIONAL")
                .status("SUCCESS")
                .build();

        transactionRepository.save(transaction);

        return PaymentResponse.builder()
                .transactionCode(transactionCode)
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status("SUCCESS")
                .message("International payment completed successfully with OTP verification")
                .build();
    }

    @RequireManagerApproval
    public PaymentResponse processRefund(RefundRequest request) {
        Transaction originalTransaction = transactionRepository
                .findByTransactionCode(request.getTransactionCode())
                .orElseThrow(() -> new RuntimeException("Transaction not found: " + request.getTransactionCode()));

        String refundCode = "REF-" + UUID.randomUUID().toString().substring(0, 8);

        Transaction refundTransaction = Transaction.builder()
                .transactionCode(refundCode)
                .amount(request.getAmount())
                .currency(originalTransaction.getCurrency())
                .type("REFUND")
                .status("SUCCESS")
                .build();

        transactionRepository.save(refundTransaction);

        return PaymentResponse.builder()
                .transactionCode(refundCode)
                .amount(request.getAmount())
                .currency(originalTransaction.getCurrency())
                .status("SUCCESS")
                .message("Refund processed successfully for transaction: " + request.getTransactionCode())
                .build();
    }
}

