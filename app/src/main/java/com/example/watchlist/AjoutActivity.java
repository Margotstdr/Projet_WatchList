package com.example.watchlist;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class AjoutActivity extends AppCompatActivity {

    private EditText etTitre, etDuree, etDateSortie, etActeurs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);   // garde les lignes EdgeToEdge/ViewCompat générées
        setContentView(R.layout.activity_ajout);
        // ... (lignes ViewCompat générées par le modèle, à ne pas supprimer)

        etTitre = findViewById(R.id.etTitre);
        etDuree = findViewById(R.id.etDuree);
        etDateSortie = findViewById(R.id.etDateSortie);
        etActeurs = findViewById(R.id.etActeurs);

        findViewById(R.id.btnEnregistrer).setOnClickListener(v -> verifierFormulaire());
        findViewById(R.id.btnAnnuler).setOnClickListener(v -> finish());
    }

    private void verifierFormulaire() {
        String titre = etTitre.getText().toString().trim();
        String duree = etDuree.getText().toString().trim();
        String date = etDateSortie.getText().toString().trim();
        String acteurs = etActeurs.getText().toString().trim();

        if (titre.isEmpty()) { erreur(R.string.erreur_titre_vide); return; }
        if (duree.isEmpty()) { erreur(R.string.erreur_duree_vide); return; }
        if (Integer.parseInt(duree) <= 0) { erreur(R.string.erreur_duree_invalide); return; }
        if (date.isEmpty()) { erreur(R.string.erreur_date_vide); return; }
        if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) { erreur(R.string.erreur_date_invalide); return; }
        if (acteurs.isEmpty()) { erreur(R.string.erreur_acteurs_vides); return; }

        Toast.makeText(this, getString(R.string.message_ajout_confirme, titre),
                Toast.LENGTH_SHORT).show();
    }

    private void erreur(int idTexte) {
        Toast.makeText(this, idTexte, Toast.LENGTH_SHORT).show();
    }
}