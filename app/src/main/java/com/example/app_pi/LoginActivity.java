package com.example.app_pi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class LoginActivity extends AppCompatActivity {

    private EditText editTextEmail, editTextPassword;

    // Pour tester les comptes existants temporairement
    private static final HashMap<String, String> comptes = new HashMap<>();

    static {
        // Ajouter des comptes fictifs : email -> password
        comptes.put("test@example.com", "123456");
        comptes.put("user@gmail.com", "password");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        //Bouton retour vers l’accueil
        ImageButton btnBackHome = findViewById(R.id.btnBackHome);
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish();   // empêche retour vers Login
        });

        // Champs
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);

        // Boutons
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvForgotPassword = findViewById(R.id.tvForgotPassword);

        // 🔐 Connexion
        btnLogin.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            // 1️⃣ Vérifier que tous les champs sont remplis
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2️⃣ Vérifier si l'utilisateur existe
            if (!comptes.containsKey(email)) {
                Toast.makeText(this, "Utilisateur non trouvé", Toast.LENGTH_SHORT).show();
                return;
            }

            // 3️⃣ Vérifier le mot de passe
            if (!comptes.get(email).equals(password)) {
                Toast.makeText(this, "Mot de passe incorrect", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Connexion réussie
            Toast.makeText(this, "Connexion réussie !", Toast.LENGTH_LONG).show();

            // ➜ Ouvre la prochaine activité (ex: dashboard)
            // startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
        });

        // 🔐 Mot de passe oublié
        tvForgotPassword.setOnClickListener(v ->
                Toast.makeText(this, "Fonction mot de passe oublié à implémenter", Toast.LENGTH_SHORT).show()
        );
    }
}
