package com.example.project2.ui.login;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.project2.MainActivity2;
import com.example.project2.api.Models;
import com.example.project2.api.RetrofitClient;
import com.example.project2.databinding.ActivityLoginBinding;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private LoginViewModel loginViewModel;
    private ActivityLoginBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loginViewModel = new ViewModelProvider(this, new LoginViewModelFactory())
                .get(LoginViewModel.class);

        final EditText usernameEditText = binding.username;
        final EditText passwordEditText = binding.password;
        final Button loginButton = binding.login;
        final ProgressBar loadingProgressBar = binding.loading;

        // Observe form validation state to enable/disable button and show errors
        loginViewModel.getLoginFormState().observe(this, loginFormState -> {
            if (loginFormState == null) return;
            loginButton.setEnabled(loginFormState.isDataValid());
            if (loginFormState.getUsernameError() != null) {
                usernameEditText.setError(getString(loginFormState.getUsernameError()));
            }
            if (loginFormState.getPasswordError() != null) {
                passwordEditText.setError(getString(loginFormState.getPasswordError()));
            }
        });

        // Text watcher to validate inputs on the fly
        TextWatcher afterTextChangedListener = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                loginViewModel.loginDataChanged(
                        usernameEditText.getText().toString(),
                        passwordEditText.getText().toString()
                );
            }
        };
        usernameEditText.addTextChangedListener(afterTextChangedListener);
        passwordEditText.addTextChangedListener(afterTextChangedListener);

        // Handle IME action done on password field
        passwordEditText.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE && loginButton.isEnabled()) {
                authenticateUser(
                        usernameEditText.getText().toString().trim(),
                        passwordEditText.getText().toString(),
                        loadingProgressBar
                );
            }
            return false;
        });

        // Handle login button click
        loginButton.setOnClickListener(v -> {
            loadingProgressBar.setVisibility(View.VISIBLE);
            authenticateUser(
                    usernameEditText.getText().toString().trim(),
                    passwordEditText.getText().toString(),
                    loadingProgressBar
            );
        });
    }

    private void authenticateUser(String email, String password, ProgressBar loadingProgressBar) {
        Models.AuthRequest request = new Models.AuthRequest(email, password);
        RetrofitClient.getApiService().login(request).enqueue(new Callback<Models.UserResponse>() {
            @Override
            public void onResponse(Call<Models.UserResponse> call, Response<Models.UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    loadingProgressBar.setVisibility(View.GONE);
                    onAuthSuccess(response.body());
                } else {
                    // Fallback: auto-register if user doesn't exist
                    registerNewUser(email, password, loadingProgressBar);
                }
            }

            @Override
            public void onFailure(Call<Models.UserResponse> call, Throwable t) {
                loadingProgressBar.setVisibility(View.GONE);
                Toast.makeText(LoginActivity.this, "Server error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void registerNewUser(String email, String password, ProgressBar loadingProgressBar) {
        Models.AuthRequest request = new Models.AuthRequest(email, password);
        RetrofitClient.getApiService().register(request).enqueue(new Callback<Models.UserResponse>() {
            @Override
            public void onResponse(Call<Models.UserResponse> call, Response<Models.UserResponse> response) {
                loadingProgressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(LoginActivity.this, "Account created!", Toast.LENGTH_SHORT).show();
                    onAuthSuccess(response.body());
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid password for existing account", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Models.UserResponse> call, Throwable t) {
                loadingProgressBar.setVisibility(View.GONE);
                Toast.makeText(LoginActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void onAuthSuccess(Models.UserResponse user) {
        SharedPreferences prefs = getSharedPreferences("WeightAppPrefs", MODE_PRIVATE);
        prefs.edit()
                .putInt("userId", user.userId)
                .putString("email", user.email)
                .putFloat("goalWeight", (float) user.goalWeight)
                .apply();

        startActivity(new Intent(LoginActivity.this, MainActivity2.class));
        finish();
    }
}
