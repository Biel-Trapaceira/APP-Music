package com.example.atividadefinal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MusicaAdapter extends RecyclerView.Adapter<MusicaAdapter.ViewH> {
    private final List<Musica> musicas;     // essa mesma lista vai estar na Activity

    public MusicaAdapter(List<Musica> musicas) {
        this.musicas = musicas;
    }

    @NonNull
    @Override
    public ViewH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_musica, parent, false);
        return new ViewH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewH h, int position) {
        Musica m = musicas.get(position);
        h.txtTitulo.setText(m.getTitulo());
        h.txtArtista.setText(m.getArtista());
        String album = (m.getAlbum() == null || m.getAlbum().isEmpty())
                ? "Sem álbum" : m.getAlbum();
        h.txtDetalhes.setText(album + " • " + m.getAno());
    }

    @Override
    public int getItemCount() {
        return musicas.size();
    }
    static class ViewH extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtArtista, txtDetalhes;
        ViewH(@NonNull View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtArtista = itemView.findViewById(R.id.txtArtista);
            txtDetalhes = itemView.findViewById(R.id.txtDetalhes);
        }
    }
}
