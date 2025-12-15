package com.example.app_pi.Controller;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

import com.example.app_pi.BD.ArticleDB;
import com.example.app_pi.Model.Article;
import com.example.app_pi.Model.User;
import com.example.app_pi.R;
import com.example.app_pi.BD.UserDB;

import java.util.List;

public class ArticlesActivity extends AppCompatActivity {

    private ListView listArticles;
    private Button btnAddArticle;
    private ArticleDB articleDB;
    private List<Article> articles;
    private ArticleAdapter adapter;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_articles);

        listArticles = findViewById(R.id.listArticles);
        btnAddArticle = findViewById(R.id.btnAddArticle);

        articleDB = new ArticleDB(this);
        articleDB.open();

        // Récupérer l'utilisateur actuel depuis Intent
        String email = getIntent().getStringExtra("email");
        UserDB userDB = new UserDB(this);
        userDB.open();
        currentUser = userDB.getUserByEmail(email);

        // Afficher le bouton Add uniquement pour l'admin
        if(currentUser != null && currentUser.getRole().equals("admin")){
            btnAddArticle.setVisibility(Button.VISIBLE);
            btnAddArticle.setOnClickListener(v -> showAddEditArticleDialog(null));
        } else {
            btnAddArticle.setVisibility(Button.GONE);
        }

        // Charger les articles
        loadArticles();

        // Modifier un article en cliquant dessus (uniquement admin)
        listArticles.setOnItemClickListener((parent, view, position, id) -> {
            Article article = articles.get(position);
            if(currentUser != null && currentUser.getRole().equals("admin")){
                showAddEditArticleDialog(article);
            }
        });
    }

    // --- Charger les articles depuis la DB ---
    private void loadArticles() {
        articles = articleDB.getAllArticles();
        adapter = new ArticleAdapter(this, articles);
        listArticles.setAdapter(adapter);
    }

    // --- Dialog pour Ajouter / Modifier un article ---
    private void showAddEditArticleDialog(Article articleToEdit){
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_edit_article);

        EditText editTitle = dialog.findViewById(R.id.editTitle);
        EditText editContent = dialog.findViewById(R.id.editContent);
        Button btnSave = dialog.findViewById(R.id.btnSaveArticle);

        // Si édition
        if(articleToEdit != null){
            editTitle.setText(articleToEdit.getTitle());
            editContent.setText(articleToEdit.getContent());
        }

        btnSave.setOnClickListener(v -> {
            String title = editTitle.getText().toString().trim();
            String content = editContent.getText().toString().trim();

            if(title.isEmpty() || content.isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if(articleToEdit == null){
                // Ajouter un nouvel article
                Article newArticle = new Article(0, title, content);
                articleDB.insertArticle(newArticle);
                Toast.makeText(this, "Article added!", Toast.LENGTH_SHORT).show();
            } else {
                // Mettre à jour l'article existant
                articleToEdit.setTitle(title);
                articleToEdit.setContent(content);
                articleDB.updateArticle(articleToEdit);
                Toast.makeText(this, "Article updated!", Toast.LENGTH_SHORT).show();
            }

            loadArticles(); // recharger la liste
            dialog.dismiss();
        });

        dialog.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        articleDB.close();
    }
}
