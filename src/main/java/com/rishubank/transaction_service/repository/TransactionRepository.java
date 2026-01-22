package com.rishubank.transaction_service.repository;


import com.rishubank.transaction_service.constants.TransactionStatus;
import com.rishubank.transaction_service.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.time.LocalDateTime;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
    List<TransactionEntity> findByFromAccountId(Long fromAccountId);
    List<TransactionEntity> findByToAccountId(Long toAccountId);
    List<TransactionEntity> findByStatus(TransactionStatus status);
    List<TransactionEntity> findByTransactionDateBetween(LocalDateTime start, LocalDateTime end);
}

