package com.example.project2.api;

public class Models {
    public static class AuthRequest {
        public String email;
        public String password;
        public Double goalWeight;

        public AuthRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }
    }

    public static class UserResponse {
        public int userId;
        public String email;
        public double goalWeight;
    }

    public static class WeightLog {
        public int id;
        public int userId;
        public double weight;
        public String date;

        public WeightLog(int userId, double weight) {
            this.userId = userId;
            this.weight = weight;
        }
    }

    public static class GoalRequest {
        public double goalWeight;

        public GoalRequest(double goalWeight) {
            this.goalWeight = goalWeight;
        }
    }
}
