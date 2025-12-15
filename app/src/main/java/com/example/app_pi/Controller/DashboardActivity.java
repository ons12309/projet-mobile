package com.example.app_pi.Controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app_pi.R;

public class DashboardActivity extends AppCompatActivity {

    private Button btnArticles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String email = getIntent().getStringExtra("email");
        if(email == null) { finish(); return; }

        btnArticles = findViewById(R.id.btnArticles);
        btnArticles.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ArticlesActivity.class);
            intent.putExtra("email", email);
            startActivity(intent);
        });
    }
}
