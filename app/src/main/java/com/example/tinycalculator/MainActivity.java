package com.example.tinycalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/**
 * A tiny calculator app that performs basic operations:
 * addition, subtraction, multiplication, and division.
 */
public class MainActivity extends AppCompatActivity {

    private EditText inputNumberOne;
    private EditText inputNumberTwo;
    private TextView resultView;

    private TextView textOperator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI components to Java variables
        inputNumberOne = findViewById(R.id.editTextNumberOne);
        inputNumberTwo = findViewById(R.id.editTextNumberTwo);
        resultView = findViewById(R.id.textResult);
        textOperator = findViewById(R.id.textOperator);

        Button addButton = findViewById(R.id.buttonAdd);
        Button subtractButton = findViewById(R.id.buttonSubtract);
        Button multiplyButton = findViewById(R.id.buttonMultiply);
        Button divideButton = findViewById(R.id.buttonDivide);

        // Addition
        addButton.setOnClickListener(view -> {
            textOperator.setText("+");
            double num1 = getNumber(inputNumberOne);
            double num2 = getNumber(inputNumberTwo);
            resultView.setText(String.valueOf(num1 + num2));
        });

        // Subtraction
        subtractButton.setOnClickListener(view -> {
            textOperator.setText("-");
            double num1 = getNumber(inputNumberOne);
            double num2 = getNumber(inputNumberTwo);
            resultView.setText(String.valueOf(num1 - num2));
        });

        // Multiplication
        multiplyButton.setOnClickListener(view -> {
            textOperator.setText("x");
            double num1 = getNumber(inputNumberOne);
            double num2 = getNumber(inputNumberTwo);
            resultView.setText(String.valueOf(num1 * num2));
        });

        // Division
        divideButton.setOnClickListener(view -> {
            textOperator.setText("/");
            double num1 = getNumber(inputNumberOne);
            double num2 = getNumber(inputNumberTwo);

            if (num2 == 0) {
                resultView.setText("Error: divide by zero");
            } else {
                resultView.setText(String.valueOf(num1 / num2));
            }
        });
    }

    private double getNumber(EditText editText) {
        String text = editText.getText().toString().trim();
        if (text.isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(text);
    }
}


