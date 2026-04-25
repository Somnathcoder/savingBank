package repository;


import org.springframework.data.jpa.repository.JpaRepository;

import model.Goal;

public interface GoalRepository extends JpaRepository<Goal, Long> {
}