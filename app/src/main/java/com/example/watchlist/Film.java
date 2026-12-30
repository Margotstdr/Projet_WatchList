package com.example.watchlist;

import java.util.ArrayList;

public class Film {

    // 1. Les attributs : ce qu'on sait sur un film ou une série
    private final String titre;
    private final int duree;
    private final String dateSortie;
    private final String acteurs;
    private final boolean serie;   // true = série, false = film
    private final boolean vu;      // true = déjà vu, false = à voir

    // 2. Le constructeur : sert à créer un Film en donnant toutes ses infos
    public Film(String titre, int duree, String dateSortie,
                String acteurs, boolean serie, boolean vu) {
        this.titre = titre;
        this.duree = duree;
        this.dateSortie = dateSortie;
        this.acteurs = acteurs;
        this.serie = serie;
        this.vu = vu;
    }

    // 3. Les getters : permettent de lire chaque attribut depuis l'extérieur
    public String getTitre() { return titre; }
    public int getDuree() { return duree; }
    public String getDateSortie() { return dateSortie; }
    public String getActeurs() { return acteurs; }
    public boolean isSerie() { return serie; }
    public boolean isVu() { return vu; }

    // 4. La liste d'exemples (5 éléments)
    public static ArrayList<Film> creerExemples() {
        ArrayList<Film> liste = new ArrayList<>();
        liste.add(new Film("Inception", 148, "16/07/2010",
                "Leonardo DiCaprio, Elliot Page", false, true));
        liste.add(new Film("Dark", 50, "01/12/2017",
                "Louis Hofmann, Lisa Vicari", true, true));
        liste.add(new Film("Interstellar", 169, "05/11/2014",
                "Matthew McConaughey, Anne Hathaway", false, false));
        liste.add(new Film("Stranger Things", 50, "15/07/2016",
                "Millie Bobby Brown, Finn Wolfhard", true, false));
        liste.add(new Film("Parasite", 132, "05/06/2019",
                "Song Kang-ho, Choi Woo-shik", false, false));
        return liste;
    }
}