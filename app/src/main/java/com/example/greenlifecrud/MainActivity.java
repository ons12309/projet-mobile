package com.example.greenlifecrud;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.greenlifecrud.databinding.ActivityMainBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity
        implements CentreAdapter.OnItemClickListener {

    private ActivityMainBinding binding;
    private CentreViewModel centreViewModel;
    private CentreAdapter adapter;
    private List<Centre> centresList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup Toolbar
        Toolbar toolbar = binding.toolbar;
        setSupportActionBar(toolbar);

        // Initialize ViewModel
        centreViewModel = new ViewModelProvider(this).get(CentreViewModel.class);

        // Setup RecyclerView
        setupRecyclerView();

        // Setup Floating Action Button
        FloatingActionButton fab = binding.fabAdd;
        fab.setOnClickListener(view -> showAddCentreDialog());

        // Observe LiveData from ViewModel
        observeViewModel();

    }

    private void setupRecyclerView() {
        adapter = new CentreAdapter(centresList, this);
        RecyclerView recyclerView = binding.recyclerViewCentres;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        recyclerView.setHasFixedSize(true);
    }

    private void observeViewModel() {
        centreViewModel.getAllCentres().observe(this, new Observer<List<Centre>>() {
            @Override
            public void onChanged(List<Centre> centres) {
                // Update UI
                centresList.clear();
                centresList.addAll(centres);
                adapter.updateData(centres);

                // Show/hide empty state
                if (centres.isEmpty()) {
                    binding.emptyStateView.setVisibility(View.VISIBLE);
                    binding.recyclerViewCentres.setVisibility(View.GONE);
                } else {
                    binding.emptyStateView.setVisibility(View.GONE);
                    binding.recyclerViewCentres.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    // Show dialog for adding new centre
    private void showAddCentreDialog() {
        showCentreDialog(null, "Ajouter un Centre");
    }

    // Show dialog for editing existing centre
    private void showEditCentreDialog(Centre centre) {
        showCentreDialog(centre, "Modifier le Centre");
    }

    private void showCentreDialog(Centre centre, String title) {
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this);

        // Inflate custom dialog layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_centre_form, null);
        builder.setView(dialogView);

        // Get references to dialog views
        TextView dialogTitle = dialogView.findViewById(R.id.textViewDialogTitle);
        TextInputLayout nomLayout = dialogView.findViewById(R.id.textInputLayoutNom);
        TextInputLayout adresseLayout = dialogView.findViewById(R.id.textInputLayoutAdresse);
        TextInputLayout latitudeLayout = dialogView.findViewById(R.id.textInputLayoutLatitude);
        TextInputLayout longitudeLayout = dialogView.findViewById(R.id.textInputLayoutLongitude);
        TextInputLayout typeLayout = dialogView.findViewById(R.id.textInputLayoutType);

        TextInputEditText editNom = dialogView.findViewById(R.id.editTextNom);
        TextInputEditText editAdresse = dialogView.findViewById(R.id.editTextAdresse);
        TextInputEditText editLatitude = dialogView.findViewById(R.id.editTextLatitude);
        TextInputEditText editLongitude = dialogView.findViewById(R.id.editTextLongitude);
        TextInputEditText editType = dialogView.findViewById(R.id.editTextType);

        // Set dialog title
        dialogTitle.setText(title);

        // If editing, pre-fill with existing data
        if (centre != null) {
            editNom.setText(centre.getNom());
            editAdresse.setText(centre.getAdresse());
            editLatitude.setText(String.valueOf(centre.getLatitude()));
            editLongitude.setText(String.valueOf(centre.getLongitude()));
            editType.setText(centre.getType());
        }

        // Clear any previous errors
        clearErrors(nomLayout, adresseLayout, latitudeLayout, longitudeLayout, typeLayout);

        // Create dialog
        AlertDialog dialog = builder.create();

        // Setup button listeners
        dialogView.findViewById(R.id.buttonCancel).setOnClickListener(v -> dialog.dismiss());
        dialogView.findViewById(R.id.buttonSave).setOnClickListener(v -> {
            // Get input values
            String nom = editNom.getText().toString().trim();
            String adresse = editAdresse.getText().toString().trim();
            String latitudeStr = editLatitude.getText().toString().trim();
            String longitudeStr = editLongitude.getText().toString().trim();
            String type = editType.getText().toString().trim();

            // Validate inputs
            if (validateInputs(nom, adresse, latitudeStr, longitudeStr, type,
                    nomLayout, adresseLayout, latitudeLayout, longitudeLayout, typeLayout)) {

                try {
                    double latitude = Double.parseDouble(latitudeStr);
                    double longitude = Double.parseDouble(longitudeStr);

                    if (centre == null) {
                        // Create new centre
                        Centre newCentre = new Centre(nom, adresse, latitude, longitude, type);
                        centreViewModel.insert(newCentre);
                        showSnackbar("Centre ajouté avec succès");
                    } else {
                        // Update existing centre
                        centre.setNom(nom);
                        centre.setAdresse(adresse);
                        centre.setLatitude(latitude);
                        centre.setLongitude(longitude);
                        centre.setType(type);
                        centreViewModel.update(centre);
                        showSnackbar("Centre modifié avec succès");
                    }

                    dialog.dismiss();

                } catch (NumberFormatException e) {
                    latitudeLayout.setError("Valeur numérique invalide");
                    longitudeLayout.setError("Valeur numérique invalide");
                }
            }
        });

        dialog.show();
    }

    private boolean validateInputs(String nom, String adresse, String latitudeStr,
                                   String longitudeStr, String type,
                                   TextInputLayout nomLayout, TextInputLayout adresseLayout,
                                   TextInputLayout latitudeLayout, TextInputLayout longitudeLayout,
                                   TextInputLayout typeLayout) {

        boolean isValid = true;

        // Validate name
        if (TextUtils.isEmpty(nom)) {
            nomLayout.setError("Le nom est requis");
            isValid = false;
        } else if (nom.length() < 3) {
            nomLayout.setError("Le nom doit contenir au moins 3 caractères");
            isValid = false;
        }

        // Validate address
        if (TextUtils.isEmpty(adresse)) {
            adresseLayout.setError("L'adresse est requise");
            isValid = false;
        } else if (adresse.length() < 5) {
            adresseLayout.setError("L'adresse doit contenir au moins 5 caractères");
            isValid = false;
        }

        // Validate latitude
        if (TextUtils.isEmpty(latitudeStr)) {
            latitudeLayout.setError("La latitude est requise");
            isValid = false;
        } else {
            try {
                double lat = Double.parseDouble(latitudeStr);
                if (lat < -90 || lat > 90) {
                    latitudeLayout.setError("La latitude doit être entre -90 et 90");
                    isValid = false;
                }
            } catch (NumberFormatException e) {
                latitudeLayout.setError("Valeur numérique invalide");
                isValid = false;
            }
        }

        // Validate longitude
        if (TextUtils.isEmpty(longitudeStr)) {
            longitudeLayout.setError("La longitude est requise");
            isValid = false;
        } else {
            try {
                double lon = Double.parseDouble(longitudeStr);
                if (lon < -180 || lon > 180) {
                    longitudeLayout.setError("La longitude doit être entre -180 et 180");
                    isValid = false;
                }
            } catch (NumberFormatException e) {
                longitudeLayout.setError("Valeur numérique invalide");
                isValid = false;
            }
        }

        // Validate type
        if (TextUtils.isEmpty(type)) {
            typeLayout.setError("Le type est requis");
            isValid = false;
        }

        return isValid;
    }

    private void clearErrors(TextInputLayout... layouts) {
        for (TextInputLayout layout : layouts) {
            layout.setError(null);
        }
    }

    // Show confirmation dialog for deletion
    private void showDeleteConfirmationDialog(Centre centre) {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Confirmer la suppression")
                .setMessage("Êtes-vous sûr de vouloir supprimer \"" + centre.getNom() + "\"?")
                .setPositiveButton("Supprimer", (dialog, which) -> {
                    centreViewModel.delete(centre);
                    showSnackbar("Centre supprimé");
                })
                .setNegativeButton("Annuler", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    // Implement OnItemClickListener methods
    @Override
    public void onEditClick(Centre centre) {
        showEditCentreDialog(centre);
    }

    @Override
    public void onDeleteClick(Centre centre) {
        showDeleteConfirmationDialog(centre);
    }

    @Override
    public void onItemClick(Centre centre) {
        // Show details or perform action on item click
        String message = String.format(
                "%s\n%s\nLatitude: %.4f\nLongitude: %.4f\nType: %s",
                centre.getNom(),
                centre.getAdresse(),
                centre.getLatitude(),
                centre.getLongitude(),
                centre.getType()
        );

        new MaterialAlertDialogBuilder(this)
                .setTitle("Détails du Centre")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }

    // Menu creation
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_delete_all) {
            if (!centresList.isEmpty()) {
                showDeleteAllConfirmationDialog();
            } else {
                showSnackbar("Aucun centre à supprimer");
            }
            return true;
        } else if (id == R.id.action_add_sample) {
            addSampleData();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showDeleteAllConfirmationDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Supprimer tous les centres")
                .setMessage("Êtes-vous sûr de vouloir supprimer tous les centres?")
                .setPositiveButton("Supprimer tout", (dialog, which) -> {
                    centreViewModel.deleteAll();
                    showSnackbar("Tous les centres ont été supprimés");
                })
                .setNegativeButton("Annuler", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void addSampleData() {
        Centre centre1 = new Centre("ÉcoCentre Central",
                "1000 Rue de l'Écologie, Centre-Ville",
                45.5088, -73.5618, "Plastique, Verre, Métal");

        Centre centre2 = new Centre("Point Recyclage Est",
                "2500 Boulevard de l'Est, Quartier Est",
                45.5188, -73.5518, "Papier, Carton, Textile");

        Centre centre3 = new Centre("Déchetterie Ouest",
                "3000 Avenue de l'Ouest, Secteur Ouest",
                45.4988, -73.5718, "Électronique, Bois, Encombrants");

        centreViewModel.insert(centre1);
        centreViewModel.insert(centre2);
        centreViewModel.insert(centre3);

        showSnackbar("Données d'exemple ajoutées");
    }

    private void showAboutDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle("À propos")
                .setMessage("Application GreenLife CRUD\n\n" +
                        "Gestion des centres de recyclage\n" +
                        "Version 1.0\n" +
                        "© 2024 GreenLife")
                .setPositiveButton("OK", null)
                .show();
    }

    private void showSnackbar(String message) {
        Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT).show();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}