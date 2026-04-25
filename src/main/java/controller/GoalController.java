package controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import model.Goal;
import service.GoalService;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@CrossOrigin
public class GoalController {

    @Autowired
    private GoalService service;

    @PostMapping
    public Goal create(@RequestBody Goal goal) {
        return service.save(goal);
    }

    @GetMapping
    public List<Goal> getAll() {
        return service.getAll();
    }
}
