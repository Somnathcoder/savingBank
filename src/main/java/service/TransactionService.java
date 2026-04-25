package service;


import model.Transaction;
import repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    public Transaction save(Transaction t) {
        return repo.save(t);
    }

    public List<Transaction> getByGoal(Long goalId) {
        return repo.findByGoalId(goalId);
    }
    
    
}