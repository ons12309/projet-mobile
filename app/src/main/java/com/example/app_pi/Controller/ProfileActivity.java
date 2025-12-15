package com.example.app_pi.Controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app_pi.Model.User;
import com.example.app_pi.R;
import com.example.app_pi.BD.UserDB;

public class ProfileActivity extends AppCompatActivity {

    private EditText editNom, editPrenom, editEmail, editPhone, editDate;
    private ImageView imgProfile;
    private Button btnUpdate, btnDelete;
    private ImageButton btnBack;
    private UserDB userDB;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Init views
        editNom = findViewById(R.id.editNom);
        editPrenom = findViewById(R.id.editPrenom);
        editEmail = findViewById(R.id.editEmail);
        editPhone = findViewById(R.id.editPhone);
        editDate = findViewById(R.id.editDate);
        imgProfile = findViewById(R.id.imgProfile);
        btnUpdate = findViewById(R.id.btnUpdateProfile);
        btnDelete = findViewById(R.id.btnDeleteProfile);
        btnBack = findViewById(R.id.btnBackDashboard);

        userDB = new UserDB(this);
        userDB.open();

        // Récupérer l’email de l’utilisateur connecté depuis Dashboard
        String email = getIntent().getStringExtra("email");
        currentUser = userDB.getUserByEmail(email);

        if (currentUser != null) {
            editNom.setText(currentUser.getNom());
            editPrenom.setText(currentUser.getPrenom());
            editEmail.setText(currentUser.getEmail());
            editPhone.setText(currentUser.getPhone());
            editDate.setText(currentUser.getDateStr());
        }

        // Retour au Dashboard
        btnBack.setOnClickListener(v -> finish());

        // Mettre à jour le profil
        btnUpdate.setOnClickListener(v -> {
            String nom = editNom.getText().toString().trim();
            String prenom = editPrenom.getText().toString().trim();
            String phone = editPhone.getText().toString().trim();
            String date = editDate.getText().toString().trim();

            if(nom.isEmpty() || prenom.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            currentUser.setNom(nom);
            currentUser.setPrenom(prenom);
            currentUser.setPhone(phone);
            currentUser.setDateStr(date);

            long res = userDB.updateUser(currentUser);
            if(res > 0) {
                Toast.makeText(this, "Profile updated!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
            }
        });

        // Supprimer le compte
        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Account")
                    .setMessage("Are you sure you want to delete your account?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        userDB.deleteUser(currentUser.getId());
                        Toast.makeText(this, "Account deleted", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(ProfileActivity.this, MainActivity.class));
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        userDB.close();
    }
}
