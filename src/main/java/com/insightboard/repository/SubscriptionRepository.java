package com.insightboard.repository;

import com.insightboard.entity.Subscription;
import com.insightboard.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    
    Optional<Subscription> findByUserAndStatus(User user, com.insightboard.entity.SubscriptionStatus status);
    
    List<Subscription> findByUser(User user);
    
    List<Subscription> findByStatus(com.insightboard.entity.SubscriptionStatus status);
}
