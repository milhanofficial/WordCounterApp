// Created by Md Milhan
package com.example.wordcounterapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // UI components
    private EditText textInput;
    private Spinner metricSpinner;
    private Button countButton;
    private TextView resultTextView;

    // Calculator instance
    private TextMetricsCalculator calculator;

    // Selected metric
    private String selectedMetric = "Sentences";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize calculator
        calculator = new TextMetricsCalculator();

        // Initialize UI components
        initializeViews();

        // Setup spinner
        setupSpinner();

        // Setup button listener
        setupButtonListener();
    }

    private void initializeViews() {
        textInput = findViewById(R.id.textInput);
        metricSpinner = findViewById(R.id.metricSpinner);
        countButton = findViewById(R.id.countButton);
        resultTextView = findViewById(R.id.resultTextView);
    }

    private void setupSpinner() {
        // Create adapter from string array
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.metric_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        metricSpinner.setAdapter(adapter);

        // Set spinner selection listener
        metricSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedMetric = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedMetric = "Sentences";
            }
        });
    }

    private void setupButtonListener() {
        countButton.setOnClickListener(v -> {
            // Get input text
            String inputText = textInput.getText().toString().trim();

            // Validate input
            if (inputText.isEmpty()) {
                showToast(getString(R.string.empty_input_warning));
                return;
            }

            // Perform counting based on selected metric
            performCounting(inputText);
        });
    }

    private void performCounting(String inputText) {
        int result = 0;

        switch (selectedMetric) {
            case "Sentences":
                result = calculator.countSentences(inputText);
                break;
            case "Words":
                result = calculator.countWords(inputText);
                break;
            case "Characters":
                result = calculator.countCharacters(inputText);
                break;
            case "Numbers":
                result = calculator.countNumbers(inputText);
                break;
        }

        // Display result
        displayResult(result);
    }

    private void displayResult(int count) {
        String resultText = getString(R.string.result_label) + count + " " + selectedMetric.toLowerCase();
        resultTextView.setText(resultText);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}