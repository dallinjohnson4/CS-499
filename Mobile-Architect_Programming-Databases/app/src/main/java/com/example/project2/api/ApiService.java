package com.example.project2.api;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {
    @POST("api/auth/register")
    Call<Models.UserResponse> register(@Body Models.AuthRequest request);

    @POST("api/auth/login")
    Call<Models.UserResponse> login(@Body Models.AuthRequest request);

    @GET("api/weights/{userId}")
    Call<List<Models.WeightLog>> getWeights(@Path("userId") int userId);

    @POST("api/weights")
    Call<Models.WeightLog> addWeight(@Body Models.WeightLog log);

    @PUT("api/users/{userId}/goal")
    Call<Models.UserResponse> updateGoal(@Path("userId") int userId, @Body Models.GoalRequest request);

    @DELETE("api/weights/{logId}")
    Call<Void> deleteWeight(@Path("logId") int logId);

    @PUT("api/weights/{logId}")
    Call<Models.WeightLog> updateWeight(@Path("logId") int logId, @Body Models.WeightLog log);

}
