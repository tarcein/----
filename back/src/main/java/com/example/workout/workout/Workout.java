package com.example.workout.workout;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "WORKOUTS")
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "workout_seq")
    @SequenceGenerator(name = "workout_seq", sequenceName = "WORKOUT_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "EXERCISE_NAME", nullable = false, length = 100)
    private String exerciseName;

    @Column(name = "WEIGHT", nullable = false, precision = 10, scale = 2)
    private BigDecimal weight;

    @Column(name = "REPS", nullable = false)
    private Integer reps;

    @Column(name = "SETS", nullable = false)
    private Integer sets;

    protected Workout() {
    }

    public Workout(String exerciseName, BigDecimal weight, Integer reps, Integer sets) {
        this.exerciseName = exerciseName;
        this.weight = weight;
        this.reps = reps;
        this.sets = sets;
    }

    public Long getId() {
        return id;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public Integer getReps() {
        return reps;
    }

    public Integer getSets() {
        return sets;
    }
}
