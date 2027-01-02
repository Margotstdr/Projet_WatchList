package com.example.watchlist;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    // Les clés des données reçues par l'Intent
    public static final String EXTRA_TITRE = "titre";
    public static final String EXTRA_DUREE = "duree";
    public static final String EXTRA_DATE = "date";
    public static final String EXTRA_ACTEURS = "acteurs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Lire les données envoyées par la liste
        String titre = getIntent().getStringExtra(EXTRA_TITRE);
        int duree = getIntent().getIntExtra(EXTRA_DUREE, 0);
        String date = getIntent().getStringExtra(EXTRA_DATE);
        String acteurs = getIntent().getStringExtra(EXTRA_ACTEURS);

        // Les afficher
        TextView tvTitre = findViewById(R.id.tvTitreDetail);
        TextView tvDuree = findViewById(R.id.tvDureeDetail);
        TextView tvDate = findViewById(R.id.tvDateDetail);
        TextView tvActeurs = findViewById(R.id.tvActeursDetail);
        tvTitre.setText(titre);
        tvDuree.setText(getString(R.string.detail_duree, duree));
        tvDate.setText(getString(R.string.detail_date_sortie, date));
        tvActeurs.setText(getString(R.string.detail_acteurs, acteurs));
    }
}