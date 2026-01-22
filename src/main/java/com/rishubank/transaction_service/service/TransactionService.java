package com.rishubank.transaction_service.service;

import com.rishubank.transaction_service.constants.TransactionStatus;
import com.rishubank.transaction_service.dto.TransactionDTO;
import com.rishubank.transaction_service.entity.TransactionEntity;
import com.rishubank.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    public TransactionDTO createTransaction(TransactionDTO dto) {
        TransactionEntity transaction = new TransactionEntity();
        transaction.setFromAccountId(dto.getFromAccountId());
        transaction.setToAccountId(dto.getToAccountId());
        transaction.setAmount(dto.getAmount());
        transaction.setTransactionType(dto.getTransactionType());
        transaction.setStatus(TransactionStatus.PENDING);
        transaction.setDescription(dto.getDescription());
        transaction.setTransactionDate(LocalDateTime.now());

        TransactionEntity saved = transactionRepository.save(transaction);
        return convertToDTO(saved);
    }

    public TransactionDTO getTransactionById(Long transactionId) {
        TransactionEntity transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        return convertToDTO(transaction);
    }

    public List<TransactionDTO> getTransactionsByFromAccount(Long fromAccountId) {
        return transactionRepository.findByFromAccountId(fromAccountId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByToAccount(Long toAccountId) {
        return transactionRepository.findByToAccountId(toAccountId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByStatus(TransactionStatus status) {
        return transactionRepository.findByStatus(status)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByDateRange(LocalDateTime start, LocalDateTime end) {
        return transactionRepository.findByTransactionDateBetween(start, end)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TransactionDTO updateTransactionStatus(Long transactionId, TransactionStatus status) {
        TransactionEntity transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        transaction.setStatus(status);
        if (status == TransactionStatus.COMPLETED) {
            transaction.setCompletionDate(LocalDateTime.now());
        }

        TransactionEntity updated = transactionRepository.save(transaction);
        return convertToDTO(updated);
    }

    private TransactionDTO convertToDTO(TransactionEntity transaction) {
        return new TransactionDTO(
                transaction.getTransactionId(),
                transaction.getFromAccountId(),
                transaction.getToAccountId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getStatus(),
                transaction.getDescription(),
                transaction.getTransactionDate(),
                transaction.getCompletionDate()
        );
    }

}
