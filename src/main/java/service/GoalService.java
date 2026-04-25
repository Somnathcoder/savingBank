package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.Goal;
import repository.GoalRepository;

import java.util.List;

@Service
public class GoalService {

    @Autowired
    private GoalRepository repo;

    public Goal save(Goal goal) {
        return repo.save(goal);
    }

    public List<Goal> getAll() {
        return repo.findAll();
    }
}