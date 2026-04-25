package model;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private double targetAmount;
    private double currentAmount;
    private LocalDate deadline;

    @ManyToOne
    private User user;

    // getters & setters
}