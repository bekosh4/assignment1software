package com.example.workout;

public class WorkoutDirector {
    private final WorkoutPlan.Builder builder;

    public WorkoutDirector(WorkoutPlan.Builder builder) {
        this.builder = builder;
    }

    public WorkoutPlan buildWeightLossPlan() {
        return builder
                .setGoal("Weight Loss")
                .setDurationWeeks(8)
                .setSessionsPerWeek(4)
                .setDifficulty("Intermediate")
                .addExercise("Running")
                .addExercise("Burpees")
                .addExercise("Jump Rope")
                .build();
    }

    public WorkoutPlan buildMuscleGainPlan() {
        return builder
                .setGoal("Muscle Gain")
                .setDurationWeeks(12)
                .setSessionsPerWeek(5)
                .setDifficulty("Advanced")
                .addExercise("Bench Press")
                .addExercise("Deadlift")
                .addExercise("Squat")
                .build();
    }

}
