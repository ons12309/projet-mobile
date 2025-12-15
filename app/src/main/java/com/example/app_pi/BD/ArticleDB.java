package com.example.app_pi.BD;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.app_pi.Model.Article;
import java.util.ArrayList;
import java.util.List;

public class ArticleDB {

    private SQLiteDatabase db;
    private BaseSQLite helper;

    public ArticleDB(Context context) {
        helper = new BaseSQLite(context);
    }

    public void open() {
        db = helper.getWritableDatabase();
    }

    public void close() {
        helper.close();
    }

    // --- CREATE ---
    public long insertArticle(Article article) {
        ContentValues cv = new ContentValues();
        cv.put(BaseSQLite.COL_ART_TITLE, article.getTitle());
        cv.put(BaseSQLite.COL_ART_CONTENT, article.getContent());
        cv.put(BaseSQLite.COL_ART_IMAGE, article.getImage());
        cv.put(BaseSQLite.COL_ART_DATE, article.getDate());
        return db.insert(BaseSQLite.TABLE_ARTICLE, null, cv);
    }

    // --- READ ALL ---
    public List<Article> getAllArticles() {
        List<Article> articles = new ArrayList<>();
        Cursor c = db.query(BaseSQLite.TABLE_ARTICLE,
                null, null, null, null, null, BaseSQLite.COL_ART_DATE + " DESC");
        if (c != null && c.moveToFirst()) {
            do {
                Article a = new Article();
                a.setId(c.getInt(c.getColumnIndexOrThrow(BaseSQLite.COL_ART_ID)));
                a.setTitle(c.getString(c.getColumnIndexOrThrow(BaseSQLite.COL_ART_TITLE)));
                a.setContent(c.getString(c.getColumnIndexOrThrow(BaseSQLite.COL_ART_CONTENT)));
                a.setImage(c.getString(c.getColumnIndexOrThrow(BaseSQLite.COL_ART_IMAGE)));
                a.setDate(c.getString(c.getColumnIndexOrThrow(BaseSQLite.COL_ART_DATE)));
                articles.add(a);
            } while (c.moveToNext());
            c.close();
        }
        return articles;
    }

    // --- UPDATE ---
    public int updateArticle(Article article) {
        ContentValues cv = new ContentValues();
        cv.put(BaseSQLite.COL_ART_TITLE, article.getTitle());
        cv.put(BaseSQLite.COL_ART_CONTENT, article.getContent());
        cv.put(BaseSQLite.COL_ART_IMAGE, article.getImage());
        cv.put(BaseSQLite.COL_ART_DATE, article.getDate());
        return db.update(BaseSQLite.TABLE_ARTICLE, cv,
                BaseSQLite.COL_ART_ID + "=?", new String[]{String.valueOf(article.getId())});
    }

    // --- DELETE ---
    public int deleteArticle(int id) {
        return db.delete(BaseSQLite.TABLE_ARTICLE, BaseSQLite.COL_ART_ID + "=?",
                new String[]{String.valueOf(id)});
    }
}