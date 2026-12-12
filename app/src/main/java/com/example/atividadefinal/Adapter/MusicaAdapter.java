package com.example.atividadefinal.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.atividadefinal.Musica;
import com.example.atividadefinal.R;

import java.util.List;

public class MusicaAdapter extends RecyclerView.Adapter<MusicaAdapter.ViewH> {

    public interface Listener {
        void onEditar(Musica musica);
        void onExcluir(Musica musica);
    }

    private final List<Musica> musicas;
    private final Listener listener;

    public MusicaAdapter(List<Musica> musicas, Listener listener) {
        this.musicas = musicas;
        this.listener = listener;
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

        h.itemView.setOnClickListener(v -> {
            int pos = h.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                listener.onEditar(musicas.get(pos));
            }
        });

        h.btnExcluir.setOnClickListener(v -> {
            int pos = h.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                listener.onExcluir(musicas.get(pos));
            }
        });
    }

    @Override
    public int getItemCount() {
        return musicas.size();
    }

    static class ViewH extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtArtista, txtDetalhes;
        ImageButton btnExcluir;

        ViewH(@NonNull View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtArtista = itemView.findViewById(R.id.txtArtista);
            txtDetalhes = itemView.findViewById(R.id.txtDetalhes);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }
}