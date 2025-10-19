package com.insightboard.repository;

import com.insightboard.entity.Transaction;
import com.insightboard.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByUser(User user);
    
    List<Transaction> findByUserOrderByCreatedAtDesc(User user);
}
