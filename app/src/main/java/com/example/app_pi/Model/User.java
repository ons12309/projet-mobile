package com.example.app_pi.Model;

public class User {

    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String phone;
    private String dateStr;
    private String role;

    // Constructeur vide
    public User() { }

    // Constructeur complet
    public User(String nom, String prenom, String email, String password, String phone, String dateStr, String role) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.dateStr = dateStr;
        this.role = role;
    }

    // Getters et setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDateStr() { return dateStr; }
    public void setDateStr(String dateStr) { this.dateStr = dateStr; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
