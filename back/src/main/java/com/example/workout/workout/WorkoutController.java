package com.example.workout.workout;

import java.math.BigDecimal;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutRepository workoutRepository;

    public WorkoutController(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    @PostMapping
    public ResponseEntity<Workout> create(@Valid @RequestBody CreateWorkoutRequest request) {
        Workout workout = new Workout(
                request.exerciseName().trim(),
                request.weight(),
                request.reps(),
                request.sets());

        return ResponseEntity.status(HttpStatus.CREATED).body(workoutRepository.save(workout));
    }

    public record CreateWorkoutRequest(
            @NotBlank @Size(max = 100) String exerciseName,
            @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal weight,
            @NotNull @Positive Integer reps,
            @NotNull @Positive Integer sets) {
    }
}
