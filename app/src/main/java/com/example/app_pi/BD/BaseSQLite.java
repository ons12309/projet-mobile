package com.example.app_pi.BD;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BaseSQLite extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "apppi.db";
    public static final int DATABASE_VERSION = 1;

    // Table User
    public static final String TABLE_USER = "User";
    public static final String COL_ID = "id";
    public static final String COL_NOM = "nom";
    public static final String COL_PRENOM = "prenom";
    public static final String COL_EMAIL = "email";
    public static final String COL_PHONE = "phone";
    public static final String COL_PASSWORD = "password";
    public static final String COL_DATE = "dateStr";
    public static final String COL_ROLE = "role";

    // Table Article
    public static final String TABLE_ARTICLE = "Article";
    public static final String COL_ART_ID = "id";
    public static final String COL_ART_TITLE = "title";
    public static final String COL_ART_CONTENT = "content";
    public static final String COL_ART_IMAGE = "image";
    public static final String COL_ART_DATE = "date";

    public BaseSQLite(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUser = "CREATE TABLE " + TABLE_USER + "(" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_NOM + " TEXT," +
                COL_PRENOM + " TEXT," +
                COL_EMAIL + " TEXT," +
                COL_PHONE + " TEXT," +
                COL_PASSWORD + " TEXT," +
                COL_DATE + " TEXT," +
                COL_ROLE + " TEXT)";
        db.execSQL(createUser);

        String createArticle = "CREATE TABLE " + TABLE_ARTICLE + "(" +
                COL_ART_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COL_ART_TITLE + " TEXT," +
                COL_ART_CONTENT + " TEXT," +
                COL_ART_IMAGE + " TEXT," +
                COL_ART_DATE + " TEXT)";
        db.execSQL(createArticle);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ARTICLE);
        onCreate(db);
    }
}