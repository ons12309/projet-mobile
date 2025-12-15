package com.example.app_pi.BD;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.app_pi.Model.User;

public class UserDB extends SQLiteOpenHelper {

    private SQLiteDatabase db;

    public UserDB(Context context) {
        super(context, "GreenLifeDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS Utilisateur (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nom TEXT," +
                "prenom TEXT," +
                "email TEXT," +
                "password TEXT," +
                "phone TEXT," +
                "dateStr TEXT," +
                "role TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Optionnel : gérer les upgrades
    }

    // Ouverture et fermeture
    public void open() { db = this.getWritableDatabase(); }
    public void close() { if(db != null && db.isOpen()) db.close(); }

    // Ajouter un utilisateur
    public long addUser(User user) {
        ContentValues values = new ContentValues();
        values.put("nom", user.getNom());
        values.put("prenom", user.getPrenom());
        values.put("email", user.getEmail());
        values.put("password", user.getPassword());
        values.put("phone", user.getPhone());
        values.put("dateStr", user.getDateStr());
        values.put("role", user.getRole());
        return db.insert("Utilisateur", null, values);
    }

    // Mettre à jour un utilisateur
    public int updateUser(User user) {
        ContentValues values = new ContentValues();
        values.put("nom", user.getNom());
        values.put("prenom", user.getPrenom());
        values.put("email", user.getEmail());
        values.put("password", user.getPassword());
        values.put("phone", user.getPhone());
        values.put("dateStr", user.getDateStr());
        values.put("role", user.getRole());
        return db.update("Utilisateur", values, "id=?", new String[]{String.valueOf(user.getId())});
    }

    // Supprimer un utilisateur
    public int deleteUser(int id) {
        return db.delete("Utilisateur", "id=?", new String[]{String.valueOf(id)});
    }

    // Vérifier si un utilisateur existe (connexion)
    public boolean checkUserExists(String email, String password) {
        if(email == null || password == null) return false;
        Cursor cursor = db.query(
                "Utilisateur",
                null,
                "email=? AND password=?",
                new String[]{email, password},
                null, null, null
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Récupérer un utilisateur par email
    public User getUserByEmail(String email) {
        if(email == null) return null;
        Cursor cursor = db.query(
                "Utilisateur",
                null,
                "email=?",
                new String[]{email},
                null, null, null
        );

        if(cursor.moveToFirst()) {
            User user = new User(
                    cursor.getString(cursor.getColumnIndexOrThrow("nom")),
                    cursor.getString(cursor.getColumnIndexOrThrow("prenom")),
                    cursor.getString(cursor.getColumnIndexOrThrow("email")),
                    cursor.getString(cursor.getColumnIndexOrThrow("password")),
                    cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                    cursor.getString(cursor.getColumnIndexOrThrow("dateStr")),
                    cursor.getString(cursor.getColumnIndexOrThrow("role"))
            );
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            cursor.close();
            return user;
        }

        cursor.close();
        return null;
    }
}
