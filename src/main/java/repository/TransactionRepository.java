package repository;


import org.springframework.data.jpa.repository.JpaRepository;

import model.Transaction;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByGoalId(Long goalId);
}
