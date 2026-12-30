package com.example.watchlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FilmAdapter extends RecyclerView.Adapter<FilmAdapter.OeuvreViewHolder> {
    private final ArrayList<Film> films;

    public FilmAdapter(ArrayList<Film> films) {
        this.films = films;
    }

    // Garde les vues d'une ligne
    public static class OeuvreViewHolder extends RecyclerView.ViewHolder {
        final TextView tvTitre;
        final TextView tvInfos;

        public OeuvreViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitre = itemView.findViewById(R.id.tvTitre);
            tvInfos = itemView.findViewById(R.id.tvInfos);
        }
    }

    // Crée une ligne vide
    @NonNull
    @Override
    public OeuvreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_film, parent, false);
        return new OeuvreViewHolder(vue);
    }

    // Remplit la ligne avec l'élément correspondant
    @Override
    public void onBindViewHolder(@NonNull OeuvreViewHolder holder, int position) {
        Film film = films.get(position);
        Context context = holder.itemView.getContext();
        String type = context.getString(film.isSerie() ? R.string.type_serie : R.string.type_film);

        holder.tvTitre.setText(film.getTitre());
        holder.tvInfos.setText(context.getString(R.string.ligne_infos, type, film.getDuree()));
    }

    // Nombre de lignes
    @Override
    public int getItemCount() {
        return films.size();
    }
}