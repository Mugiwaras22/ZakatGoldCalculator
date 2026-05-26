package com.MuhammadAmirulFarhan.zakatgoldcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etValue;
    RadioGroup rgType;
    TextView tvTotalValue, tvZakatPayable, tvTotalZakat, tvNotice;
    Button btnCalculate, btnClear;
    CardView cardResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackgroundColor(android.graphics.Color.parseColor("#121212"));
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        etWeight.setHintTextColor(android.graphics.Color.parseColor("#888888"));
        etValue.setHintTextColor(android.graphics.Color.parseColor("#888888"));
        rgType = findViewById(R.id.rgType);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvZakatPayable = findViewById(R.id.tvZakatPayable);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);
        tvNotice = findViewById(R.id.tvNotice);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnClear = findViewById(R.id.btnClear);
        cardResult = findViewById(R.id.cardResult);
        btnCalculate.setOnClickListener(v -> calculateZakat());
        btnClear.setOnClickListener(v -> {
            etWeight.setText("");
            etValue.setText("");
            rgType.check(R.id.rbKeep);
            cardResult.setVisibility(View.GONE);
            etWeight.setError(null);
            etValue.setError(null);
            Toast.makeText(this, "Cleared!", Toast.LENGTH_SHORT).show();
        });
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etValue.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter gold weight");
            return;
        }
        if (valueStr.isEmpty()) {
            etValue.setError("Please enter gold value");
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double valuePerGram = Double.parseDouble(valueStr);

        if (weight <= 0 || valuePerGram <= 0) {
            Toast.makeText(this, "Values must be greater than 0",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgType.getCheckedRadioButtonId();
        double X = (selectedId == R.id.rbKeep) ? 85.0 : 200.0;

        double totalGoldValue = weight * valuePerGram;
        double zakatWeight = weight - X;

        cardResult.setVisibility(View.VISIBLE);

        if (zakatWeight <= 0) {
            tvTotalValue.setText("RM " + String.format("%.2f", totalGoldValue));
            tvZakatPayable.setText("RM 0.00");
            tvTotalZakat.setText("RM 0.00");
            tvNotice.setText("Your gold does not reach the nisab threshold. No zakat is required.");
        } else {
            double zakatPayableValue = zakatWeight * valuePerGram;
            double totalZakat = zakatPayableValue * 0.025;

            tvTotalValue.setText("RM " + String.format("%.2f", totalGoldValue));
            tvZakatPayable.setText("RM " + String.format("%.2f", zakatPayableValue));
            tvTotalZakat.setText("RM " + String.format("%.2f", totalZakat));
            tvNotice.setText("Zakat is payable. Please pay before end of hawl (1 Islamic year).");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Check out my Zakat Calculator app! " +
                            "https://github.com/Mugiwaras22/ZakatGoldCalculator");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        } else if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}