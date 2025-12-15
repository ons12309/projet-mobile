package com.example.app_pi.Model;

public class Article {
    private int id;
    private String title;
    private String content;
    private String image;
    private String date;

    // Constructeur vide
    public Article() {
    }

    // Constructeur avec paramètres
    public Article(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.image = "";
        this.date = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());
    }

    // Constructeur complet
    public Article(int id, String title, String content, String image, String date) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.image = image;
        this.date = date;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}