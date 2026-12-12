package com.example.project2;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CursorAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.project2.databinding.ActivityLoginBinding;
import com.example.project2.databinding.ActivityMainBinding;
import com.example.project2.ui.login.LoginViewModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;


public class MainActivity2 extends AppCompatActivity {
    private final WeightDatabase database = new WeightDatabase(this);
    private ActivityMainBinding binding;

    @SuppressLint("Range")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set up the content view
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Set up the content elements
        final EditText weightEditText = binding.editTextText;
        final Button weightButton = binding.button;
        final GridView weightView = binding.dynamic;
        final TextView textView = binding.textView;
        final Button goalWeight = binding.goalWeight;

        //Check if the SMS permissions have been approved
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                != PackageManager.PERMISSION_GRANTED) {

            // Request the permission
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.SEND_SMS}, 101);
        }

        //Update the GridView
        updateTable(weightView);

        //Update the Goal Weight
        SharedPreferences preference = getSharedPreferences("UserGoals", MODE_PRIVATE);
        String savedGoal = preference.getString("goal_weight", "0");
        textView.setText("Goal: " + savedGoal);

        //When the weight log button is pressed
        weightButton.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {
                String input = weightEditText.getText().toString().trim();
                int currentWeight = Integer.parseInt(input);

                if (input.equalsIgnoreCase("Current Weight") || input.isEmpty()) { //Check if a weight is stored
                    Toast.makeText(binding.getRoot().getContext(), "This did not work", Toast.LENGTH_SHORT).show();
                } else {
                    long value = database.addWeight(Integer.parseInt(weightEditText.getText().toString()), LocalDate.now()); // Add the weight to the database


                    updateTable(weightView); //Update the GridView
                    SharedPreferences prefs = getSharedPreferences("UserGoals", MODE_PRIVATE);
                    int goalWeight = Integer.parseInt(prefs.getString("goal_weight", "0"));

                    // Check if goal is reached (and ensure goal isn't 0)
                    if (goalWeight > 0 && currentWeight <= goalWeight) {
                        sendSuccessSMS(input); //Send SMS
                    }
                }
            }
        });

        //When a weight item is pressed
        weightView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //Get the string from the clicked position
                String itemValue = (String) parent.getItemAtPosition(position);

                //Extract just the weight (since your string is "180 - 2024-04-18")
                String weightOnly = itemValue.split(" - ")[0];

                //Delete from DB and refresh
                database.deleteWeight(weightOnly);
                updateTable(weightView);

                Toast.makeText(MainActivity2.this, "Deleted: " + weightOnly, Toast.LENGTH_SHORT).show();
            }
        });

        //When a weight item is held
        weightView.setOnItemLongClickListener((parent, view, position, id) -> {
            String itemValue = (String) parent.getItemAtPosition(position);
            String weightOnly = itemValue.split(" - ")[0];

            final EditText input = new EditText(this);
            input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER); // Opens the number pad
            input.setText(weightOnly);

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Edit Weight")
                    .setView(input)
                    .setPositiveButton("Update", (dialog, which) -> {
                        String newWeight = input.getText().toString();
                        database.updateWeight(weightOnly, newWeight);
                        updateTable(weightView); // Refresh your GridView
                        Toast.makeText(this, "Updated successfully", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();

            return true;
        });

        //When the goal weight button is pressed
        goalWeight.setOnClickListener(v -> {
            final EditText input = new EditText(this);
            input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);

            // Retrieve the current goal if it exists
            SharedPreferences prefs = getSharedPreferences("UserGoals", MODE_PRIVATE);
            String currentGoal = prefs.getString("goal_weight", "0");
            input.setText(currentGoal);

            new AlertDialog.Builder(this)
                    .setTitle("Set Goal Weight")
                    .setView(input)
                    .setPositiveButton("Save", (dialog, which) -> {
                        String newGoal = input.getText().toString();

                        // Save to SharedPreferences
                        prefs.edit().putString("goal_weight", newGoal).apply();

                        Toast.makeText(this, "Goal set to " + newGoal, Toast.LENGTH_SHORT).show();
                        binding.textView.setText("Goal: " + newGoal);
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

    @SuppressLint("Range")
    public void updateTable(GridView gridView) {    //Update table method
        ArrayList<String> theList = new ArrayList<>();
        Cursor data = database.recieveWeights();

        if (data != null && data.moveToFirst()) { // This moves the cursor to the first row
            do {
                int weightIndex = data.getColumnIndex("weight");
                int dateIndex = data.getColumnIndex("date");

                if (weightIndex != -1 && dateIndex != -1) {
                    String weight = data.getString(weightIndex);
                    String date = data.getString(dateIndex);

                    theList.add(weight + " - " + date);
                }
            } while (data.moveToNext());
        }
        // Create the ListAdapter
        ListAdapter listAdapter = new ArrayAdapter<>(MainActivity2.this, android.R.layout.simple_list_item_1, theList);
        gridView.setAdapter(listAdapter);

        data.close(); // Close the cursor
    }

    private void sendSuccessSMS(String weight) { //Send SMS message
        try {
            SmsManager smsManager = SmsManager.getDefault();
            // Replace with the phone number you want to notify
            smsManager.sendTextMessage("5551234567", null,
                    "Goal Reached! New weight is: " + weight, null, null);
            Toast.makeText(this, "Goal SMS Sent!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "SMS failed to send", Toast.LENGTH_SHORT).show();
        }
    }
}