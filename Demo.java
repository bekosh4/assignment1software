package com.example.workout;

public class Demo {
    public static void main(String[] args) {
        WorkoutPlan.Builder builder = new WorkoutPlan.Builder();
        WorkoutDirector director = new WorkoutDirector(builder);

        WorkoutPlan weightLoss = director.buildWeightLossPlan();
        WorkoutPlan muscleGain = director.buildMuscleGainPlan();

        System.out.println(weightLoss);
        System.out.println(muscleGain);

        WorkoutPlan custom = new WorkoutPlan.Builder()
                .setGoal("Flexibility")
                .setDurationWeeks(6)
                .setSessionsPerWeek(3)
                .setDifficulty("Beginner")
                .addExercise("Yoga")
                .addExercise("Stretching")
                .build();

        System.out.println(custom);
    }
}
