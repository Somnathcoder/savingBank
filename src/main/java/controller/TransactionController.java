package controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import model.Transaction;
import service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping
    public Transaction save(@RequestBody Transaction t) {
        return service.save(t);
    }

    @GetMapping("/{goalId}")
    public List<Transaction> getByGoal(@PathVariable Long goalId) {
        return service.getByGoal(goalId);
    }
}
