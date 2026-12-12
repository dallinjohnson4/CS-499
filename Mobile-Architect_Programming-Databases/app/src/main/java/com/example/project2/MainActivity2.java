package com.example.project2;

import android.Manifest;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.project2.api.Models;
import com.example.project2.api.RetrofitClient;
import com.example.project2.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity2 extends AppCompatActivity {
    private ActivityMainBinding binding;
    private int userId;
    private double savedGoalWeight;
    private final List<Models.WeightLog> currentLogs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        final EditText weightEditText = binding.editTextText;
        final Button weightButton = binding.button;
        final GridView weightView = binding.dynamic;
        final TextView textView = binding.textView;
        final Button goalWeightBtn = binding.goalWeight;

        // Load logged-in user info saved from LoginActivity
        SharedPreferences prefs = getSharedPreferences("WeightAppPrefs", MODE_PRIVATE);
        userId = prefs.getInt("userId", -1);
        savedGoalWeight = prefs.getFloat("goalWeight", 0f);
        textView.setText("Goal: " + savedGoalWeight);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.SEND_SMS}, 101);
        }

        // Fetch initial weights from Node.js API
        fetchWeightsFromServer(weightView);

        // Log new weight (POST /api/weights)
        weightButton.setOnClickListener(v -> {
            String input = weightEditText.getText().toString().trim();
            if (input.isEmpty() || input.equalsIgnoreCase("Current Weight")) {
                Toast.makeText(this, "Please enter a valid weight", Toast.LENGTH_SHORT).show();
                return;
            }

            double newWeight;
            try {
                newWeight = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
                return;
            }

            Models.WeightLog log = new Models.WeightLog(userId, newWeight);
            RetrofitClient.getApiService().addWeight(log).enqueue(new Callback<Models.WeightLog>() {
                @Override
                public void onResponse(Call<Models.WeightLog> call, Response<Models.WeightLog> response) {
                    if (response.isSuccessful()) {
                        weightEditText.setText("");
                        fetchWeightsFromServer(weightView);

                        if (savedGoalWeight > 0 && newWeight <= savedGoalWeight) {
                            sendSuccessSMS(String.valueOf(newWeight));
                        }
                    } else {
                        Toast.makeText(MainActivity2.this, "Failed to log weight", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Models.WeightLog> call, Throwable t) {
                    Toast.makeText(MainActivity2.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });

        // Tap item to delete (DELETE /api/weights/:logId)
        weightView.setOnItemClickListener((parent, view, position, id) -> {
            Models.WeightLog selectedLog = currentLogs.get(position);
            RetrofitClient.getApiService().deleteWeight(selectedLog.id).enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if (response.isSuccessful()) {
                        fetchWeightsFromServer(weightView);
                        Toast.makeText(MainActivity2.this, "Deleted: " + selectedLog.weight, Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    Toast.makeText(MainActivity2.this, "Delete failed", Toast.LENGTH_SHORT).show();
                }
            });
        });

        // Long-press item to edit (PUT /api/weights/:logId)
        weightView.setOnItemLongClickListener((parent, view, position, id) -> {
            Models.WeightLog selectedLog = currentLogs.get(position);

            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            input.setText(String.valueOf(selectedLog.weight));

            new AlertDialog.Builder(this)
                    .setTitle("Edit Weight")
                    .setView(input)
                    .setPositiveButton("Update", (dialog, which) -> {
                        String updatedStr = input.getText().toString().trim();
                        if (!updatedStr.isEmpty()) {
                            double updatedVal = Double.parseDouble(updatedStr);
                            Models.WeightLog updatedLog = new Models.WeightLog(userId, updatedVal);

                            RetrofitClient.getApiService().updateWeight(selectedLog.id, updatedLog)
                                    .enqueue(new Callback<Models.WeightLog>() {
                                        @Override
                                        public void onResponse(Call<Models.WeightLog> call, Response<Models.WeightLog> response) {
                                            if (response.isSuccessful()) {
                                                fetchWeightsFromServer(weightView);
                                                Toast.makeText(MainActivity2.this, "Updated successfully", Toast.LENGTH_SHORT).show();
                                            }
                                        }

                                        @Override
                                        public void onFailure(Call<Models.WeightLog> call, Throwable t) {
                                            Toast.makeText(MainActivity2.this, "Update failed", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();

            return true;
        });

        // Update Goal Weight (PUT /api/users/:userId/goal)
        goalWeightBtn.setOnClickListener(v -> {
            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            input.setText(String.valueOf(savedGoalWeight));

            new AlertDialog.Builder(this)
                    .setTitle("Set Goal Weight")
                    .setView(input)
                    .setPositiveButton("Save", (dialog, which) -> {
                        String newGoalStr = input.getText().toString().trim();
                        if (!newGoalStr.isEmpty()) {
                            double newGoal = Double.parseDouble(newGoalStr);
                            Models.GoalRequest req = new Models.GoalRequest(newGoal);

                            RetrofitClient.getApiService().updateGoal(userId, req)
                                    .enqueue(new Callback<Models.UserResponse>() {
                                        @Override
                                        public void onResponse(Call<Models.UserResponse> call, Response<Models.UserResponse> response) {
                                            if (response.isSuccessful()) {
                                                savedGoalWeight = newGoal;
                                                prefs.edit().putFloat("goalWeight", (float) newGoal).apply();
                                                textView.setText("Goal: " + newGoal);
                                                Toast.makeText(MainActivity2.this, "Goal set to " + newGoal, Toast.LENGTH_SHORT).show();
                                            }
                                        }

                                        @Override
                                        public void onFailure(Call<Models.UserResponse> call, Throwable t) {
                                            Toast.makeText(MainActivity2.this, "Failed to update goal", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void fetchWeightsFromServer(GridView gridView) {
        RetrofitClient.getApiService().getWeights(userId).enqueue(new Callback<List<Models.WeightLog>>() {
            @Override
            public void onResponse(Call<List<Models.WeightLog>> call, Response<List<Models.WeightLog>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    currentLogs.clear();
                    currentLogs.addAll(response.body());
                    ArrayList displayList = new ArrayList<>();
                    for (Models.WeightLog item : currentLogs) {
                        displayList.add(item.weight + " - " + item.date);
                    }
                    ArrayAdapter adapter = new ArrayAdapter<>(
                MainActivity2.this,
                        android.R.layout.simple_list_item_1,
                        displayList
                    );
                    gridView.setAdapter(adapter);
                }
            }
            @Override
            public void onFailure(Call<List<Models.WeightLog>> call, Throwable t) {
                Toast.makeText(MainActivity2.this, "Could not load weights", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void sendSuccessSMS(String weight) {
        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage("5551234567", null,
                    "Goal Reached! New weight is: " + weight, null, null);
            Toast.makeText(this, "Goal SMS Sent!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "SMS failed to send", Toast.LENGTH_SHORT).show();
        }
    }
}
