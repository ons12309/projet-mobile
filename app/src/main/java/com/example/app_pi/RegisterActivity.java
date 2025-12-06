package com.example.app_pi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;

public class RegisterActivity extends AppCompatActivity {

    private EditText editTextNom, editTextPrenom, editTextEmail, editTextPassword,
            editTextPasswordConf, editTextPhone, editTextDate;
    private Button buttonValider;

    // Pour tester les doublons temporairement (basé sur email, plus logique)
    private static HashSet<String> utilisateurs = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // 🔙 Bouton retour vers l’accueil
        ImageButton btnBackHome = findViewById(R.id.btnBackHome);
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // 🔽 Initialisation des champs
        editTextNom = findViewById(R.id.editTextNom);
        editTextPrenom = findViewById(R.id.editTextPrenom);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextPasswordConf = findViewById(R.id.editTextPasswordConf);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextDate = findViewById(R.id.editTextDate);
        buttonValider = findViewById(R.id.buttonValider);

        // 🟦 Bouton "Valider"
        buttonValider.setOnClickListener(v -> {

            String nom = editTextNom.getText().toString().trim();
            String prenom = editTextPrenom.getText().toString().trim();
            String email = editTextEmail.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();
            String passwordConf = editTextPasswordConf.getText().toString().trim();
            String phone = editTextPhone.getText().toString().trim();
            String dateStr = editTextDate.getText().toString().trim();

            // 1️⃣ Vérifier que les champs obligatoires sont remplis
            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty()
                    || password.isEmpty() || passwordConf.isEmpty() || dateStr.isEmpty()) {

                Toast.makeText(this, "Veuillez remplir tous les champs obligatoires", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2️⃣ Vérifier doublon email
            if (utilisateurs.contains(email)) {
                Toast.makeText(this, "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show();
                return;
            }

            // 3️⃣ Vérifier mots de passe identiques
            if (!password.equals(passwordConf)) {
                Toast.makeText(this, "Les mots de passe ne correspondent pas", Toast.LENGTH_SHORT).show();
                return;
            }

            // 4️⃣ Vérifier date valide
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);

            try {
                Date dateNaissance = sdf.parse(dateStr);

                if (dateNaissance.after(new Date())) {
                    Toast.makeText(this, "La date de naissance ne peut pas être dans le futur", Toast.LENGTH_SHORT).show();
                    return;
                }

            } catch (ParseException e) {
                Toast.makeText(this, "Format de date invalide (jj/mm/aaaa)", Toast.LENGTH_SHORT).show();
                return;
            }

            // 5️⃣ Vérifier téléphone (optionnel amélioré)
            if (!phone.isEmpty() && phone.length() != 8) {
                Toast.makeText(this, "Numéro de téléphone invalide (8 chiffres)", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ TOUT EST OK
            utilisateurs.add(email); // on enregistre l'email comme utilisateur inscrit

            Toast.makeText(this, "Inscription réussie !", Toast.LENGTH_LONG).show();

            // Plus tard → insertion SQLite + redirection auto
        });
    }
}
