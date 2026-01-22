package com.rishubank.transaction_service.controller;

import com.rishubank.transaction_service.constants.TransactionStatus;
import com.rishubank.transaction_service.dto.TransactionDTO;
import com.rishubank.transaction_service.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;
    @PostMapping
    public ResponseEntity<TransactionDTO> createTransaction(@RequestBody TransactionDTO dto) {
        TransactionDTO created = transactionService.createTransaction(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionDTO> getTransaction(@PathVariable Long transactionId) {
        TransactionDTO transaction = transactionService.getTransactionById(transactionId);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/from/{fromAccountId}")
    public ResponseEntity<List<TransactionDTO>> getFromAccountTransactions(
            @PathVariable Long fromAccountId) {
        List<TransactionDTO> transactions = transactionService.getTransactionsByFromAccount(fromAccountId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/to/{toAccountId}")
    public ResponseEntity<List<TransactionDTO>> getToAccountTransactions(
            @PathVariable Long toAccountId) {
        List<TransactionDTO> transactions = transactionService.getTransactionsByToAccount(toAccountId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByStatus(
            @PathVariable String status) {
        TransactionStatus transactionStatus = TransactionStatus.valueOf(status);
        List<TransactionDTO> transactions = transactionService.getTransactionsByStatus(transactionStatus);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    @PutMapping("/{transactionId}/status/{status}")
    public ResponseEntity<TransactionDTO> updateTransactionStatus(
            @PathVariable Long transactionId,
            @PathVariable String status) {
        TransactionStatus transactionStatus = TransactionStatus.valueOf(status);
        TransactionDTO updated = transactionService.updateTransactionStatus(transactionId, transactionStatus);
        return ResponseEntity.ok(updated);
    }

}

