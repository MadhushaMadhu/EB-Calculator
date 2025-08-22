package com.example.electricitybillcalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText inputID;
    private TextView totalID;
    private Button calculateID;
    private ImageView logoID;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize the views
        inputID = findViewById(R.id.inputID);
        totalID = findViewById(R.id.totalID);
        calculateID = findViewById(R.id.calculateID);
        logoID = findViewById(R.id.logoID);

        // Set the opacity to 70%
        logoID.setAlpha(0.7f);

        // Set a click listener for the calculate button
        calculateID.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateBill();
                inputID.setText("");
            }
        });
    }

    private void calculateBill(){
        String inputText = inputID.getText().toString();
        if(inputText.isEmpty()){
            Toast.makeText(this, "Please enter the units consumed", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            int units = Integer.parseInt(inputText);
            double billAmount = calculateElectricityBill(units);
            totalID.setText("Total Bill: RS " + String.format("%.2f", billAmount));

            if (billAmount < 3000) {
                totalID.setTextColor(getResources().getColor(android.R.color.background_dark));
                Toast.makeText(this, "Great! You are saving the power.", Toast.LENGTH_LONG).show();
            } else {
                totalID.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                Toast.makeText(this, "Oops! You want to utilize the power", Toast.LENGTH_LONG).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input. Please enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private double calculateElectricityBill(int units) {
        double totalCost = 0.0;

        if (units <= 60) {
            totalCost = units * 7.85; // Rate for the first 60 units
        } else if (units <= 90) {
            totalCost = (60 * 7.85) + (units - 60) * 10.00; // Rate for 61-90 units
        } else if (units <= 120) {
            totalCost = (60 * 7.85) + (30 * 10.00) + (units - 90) * 27.75; // Rate for 91-120 units
        } else if (units <= 180) {
            totalCost = (60 * 7.85) + (30 * 10.00) + (30 * 27.75) + (units - 120) * 32.00; // Rate for 121-180 units
        } else {
            totalCost = (60 * 7.85) + (30 * 10.00) + (30 * 27.75) + (60 * 32.00) + (units - 180) * 45.00; // Rate for above 180 units
        }

        return totalCost;
    }
}