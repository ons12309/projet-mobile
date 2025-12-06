package com.example.app_pi;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // On lie cette activité à son layout XML
        setContentView(R.layout.activity_main);

        // On récupère les boutons depuis le layout
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);

        // Quand l'utilisateur clique sur "Se connecter"
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent); // lance LoginActivity
        });

        // Quand l'utilisateur clique sur "S'inscrire"
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent); // lance RegisterActivity
        });
    }
}
