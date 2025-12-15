package com.example.app_pi.Controller;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app_pi.Model.User;
import com.example.app_pi.R;
import com.example.app_pi.BD.UserDB;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RegisterActivity extends AppCompatActivity {

    private EditText editTextNom, editTextPrenom, editTextEmail, editTextPassword,
            editTextPasswordConf, editTextPhone, editTextDate;
    private Button buttonValider;
    private ImageButton btnBack;
    private UserDB userDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        btnBack = findViewById(R.id.btnBackMain);
        btnBack.setOnClickListener(v -> finish());

        editTextNom = findViewById(R.id.editTextNom);
        editTextPrenom = findViewById(R.id.editTextPrenom);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextPasswordConf = findViewById(R.id.editTextPasswordConf);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextDate = findViewById(R.id.editTextDate);
        buttonValider = findViewById(R.id.buttonValider);

        userDB = new UserDB(this);
        userDB.open();

        buttonValider.setOnClickListener(v -> {
            String nom = editTextNom.getText().toString().trim();
            String prenom = editTextPrenom.getText().toString().trim();
            String email = editTextEmail.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();
            String passwordConf = editTextPasswordConf.getText().toString().trim();
            String phone = editTextPhone.getText().toString().trim();
            String dateStr = editTextDate.getText().toString().trim();

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()
                    || passwordConf.isEmpty() || dateStr.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(passwordConf)) {
                Toast.makeText(this, "Les mots de passe ne correspondent pas", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!email.matches("[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+")) {
                Toast.makeText(this, "Email invalide", Toast.LENGTH_SHORT).show();
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            try {
                Date date = sdf.parse(dateStr);
                if (date.after(new Date())) {
                    Toast.makeText(this, "La date ne peut pas être dans le futur", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (ParseException e) {
                Toast.makeText(this, "Format de date invalide (jj/mm/aaaa)", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!phone.isEmpty() && phone.length() != 8) {
                Toast.makeText(this, "Numéro de téléphone invalide", Toast.LENGTH_SHORT).show();
                return;
            }

            // Vérifier si l'email existe déjà
            if (userDB.getUserByEmail(email) != null) {
                Toast.makeText(this, "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = new User(nom, prenom, email, password, phone, dateStr, "user");
            long id = userDB.addUser(user);

            if (id > 0) {
                Toast.makeText(this, "Inscription réussie !", Toast.LENGTH_LONG).show();

                SharedPreferences prefs = getSharedPreferences("session", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("user_email", email);
                editor.apply();

                Intent intent = new Intent(RegisterActivity.this, DashboardActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Erreur lors de l'inscription", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        userDB.close();
    }
}