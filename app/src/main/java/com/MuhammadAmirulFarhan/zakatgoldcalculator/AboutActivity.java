package com.MuhammadAmirulFarhan.zakatgoldcalculator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Make GitHub URL clickable
        TextView tvGithub = findViewById(R.id.tvGithub);
        tvGithub.setOnClickListener(v -> {
            Intent browser = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://github.com/Mugiwaras22/ZakatGoldCalculator"));
            startActivity(browser);
        });
    }
}