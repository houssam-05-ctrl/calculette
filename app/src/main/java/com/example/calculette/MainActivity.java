package com.example.calculette;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    TextView tvExpression, tvResult;
    String currentNumber = "";
    double result = 0;
    String operator = "";
    boolean isNewInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        // Number buttons
        numberClick(R.id.btn0, "0");
        numberClick(R.id.btn1, "1");
        numberClick(R.id.btn2, "2");
        numberClick(R.id.btn3, "3");
        numberClick(R.id.btn4, "4");
        numberClick(R.id.btn5, "5");
        numberClick(R.id.btn6, "6");
        numberClick(R.id.btn7, "7");
        numberClick(R.id.btn8, "8");
        numberClick(R.id.btn9, "9");
        numberClick(R.id.btnDecimal, ".");

        // Operators (iPhone behavior)
        operatorClick(R.id.btnPlus, "+");
        operatorClick(R.id.btnMinus, "-");
        operatorClick(R.id.btnMultiply, "*");
        operatorClick(R.id.btnDivide, "/");

        // Equal
        findViewById(R.id.btnEqual).setOnClickListener(v -> performEqual());

        // AC / C
        findViewById(R.id.btnAC).setOnClickListener(v -> clearAll());

        // +/-
        findViewById(R.id.btnPlusMinus).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                if (currentNumber.startsWith("-"))
                    currentNumber = currentNumber.substring(1);
                else
                    currentNumber = "-" + currentNumber;
                tvResult.setText(currentNumber);
            }
        });

        // %
        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                double num = Double.parseDouble(currentNumber);
                num = result * (num / 100);
                currentNumber = format(num);
                tvResult.setText(currentNumber);
                isNewInput = true;
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.top_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_placeholder) {
            Toast.makeText(this, "Placeholder clicked", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    // Number input
    private void numberClick(int id, String value) {
        findViewById(id).setOnClickListener(v -> {
            if (isNewInput) {
                currentNumber = "";
                isNewInput = false;
            }
            if (value.equals(".") && currentNumber.contains(".")) return;
            currentNumber += value;
            tvResult.setText(currentNumber);
        });
    }

    // Operator input (iPhone continuous calculation)
    private void operatorClick(int id, String op) {
        findViewById(id).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                double num = Double.parseDouble(currentNumber);
                if (operator.isEmpty()) {
                    result = num;
                } else {
                    result = calculate(result, num, operator);
                }
                tvResult.setText(format(result));
                currentNumber = format(result);
            }
            operator = op;
            isNewInput = true;
        });
    }

    private void performEqual() {
        if (operator.isEmpty() || currentNumber.isEmpty()) return;
        double num = Double.parseDouble(currentNumber);
        result = calculate(result, num, operator);
        tvResult.setText(format(result));
        currentNumber = format(result);
        operator = "";
        isNewInput = true;
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b == 0 ? 0 : a / b;
        }
        return b;
    }

    private void clearAll() {
        currentNumber = "";
        result = 0;
        operator = "";
        tvExpression.setText("");
        tvResult.setText("0");
        isNewInput = true;
    }

    private String format(double value) {
        if (value == (long) value)
            return String.format(Locale.ROOT, "%d", (long) value);
        else
            return String.valueOf(value);
    }
}
