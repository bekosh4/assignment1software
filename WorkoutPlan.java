package com.example.workout;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public final class WorkoutPlan {
    private final String goal;
    private final int durationWeeks;
    private final List<String> exercises;
    private final int sessionsPerWeek;
    private final String difficulty;

    private WorkoutPlan(Builder builder) {
        this.goal = builder.goal;
        this.durationWeeks = builder.durationWeeks;
        this.exercises = Collections.unmodifiableList(new ArrayList<>(builder.exercises));
        this.sessionsPerWeek = builder.sessionsPerWeek;
        this.difficulty = builder.difficulty;
    }

    public String getGoal() { return goal; }
    public int getDurationWeeks() { return durationWeeks; }
    public List<String> getExercises() { return exercises; }
    public int getSessionsPerWeek() { return sessionsPerWeek; }
    public String getDifficulty() { return difficulty; }

    @Override
    public String toString() {
        return "Workout Plan\n" +
                "Goal: " + goal + "\n" +
                "Duration: " + durationWeeks + " weeks\n" +
                "Sessions per week: " + sessionsPerWeek + "\n" +
                "Difficulty: " + difficulty + "\n" +
                "Exercises: " + exercises + "\n";
    }

    public static class Builder {
        private String goal = "General Fitness";
        private int durationWeeks = 4;
        private List<String> exercises = new ArrayList<>();
        private int sessionsPerWeek = 3;
        private String difficulty = "Beginner";

        public Builder setGoal(String goal) {
            this.goal = Objects.requireNonNull(goal, "goal");
            return this;
        }

        public Builder setDurationWeeks(int weeks) {
            if (weeks <= 0) throw new IllegalArgumentException("Duration must be positive");
            this.durationWeeks = weeks;
            return this;
        }

        public Builder addExercise(String exercise) {
            this.exercises.add(Objects.requireNonNull(exercise, "exercise"));
            return this;
        }

        public Builder setSessionsPerWeek(int sessions) {
            if (sessions <= 0) throw new IllegalArgumentException("Sessions must be positive");
            this.sessionsPerWeek = sessions;
            return this;
        }

        public Builder setDifficulty(String difficulty) {
            this.difficulty = Objects.requireNonNull(difficulty, "difficulty");
            return this;
        }

        public WorkoutPlan build() {
            if (exercises.isEmpty()) {
                throw new IllegalStateException("Workout plan must at least one exercise");
            }
            return new WorkoutPlan(this);
        }
    }
}
