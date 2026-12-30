package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

public class CalculatorActivity extends AppCompatActivity {
    EditText editTextFirst;
    EditText editTextSecond;
    TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);
        editTextFirst = findViewById(R.id.editTextFirst);
        editTextSecond = findViewById(R.id.editTextSecond);
        textViewResult = findViewById(R.id.textViewResult);

        findViewById(R.id.buttonAdd).setOnClickListener(v -> showResult('+'));
        findViewById(R.id.buttonSubtract).setOnClickListener(v -> showResult('-'));
        findViewById(R.id.buttonMultiply).setOnClickListener(v -> showResult('*'));
        findViewById(R.id.buttonDivide).setOnClickListener(v -> showResult('/'));
        findViewById(R.id.buttonClear).setOnClickListener(v -> {
            editTextFirst.setText("");
            editTextSecond.setText("");
            textViewResult.setText("");
            editTextFirst.requestFocus();
        });
    }

    private void showResult(char operator) {
        String first = editTextFirst.getText().toString();
        String second = editTextSecond.getText().toString();
        textViewResult.setText(Calculator.calculate(first, second, operator));
    }
}
