package com.example.atividadefinal;

import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.atividadefinal.Adapter.MusicaAdapter;
import com.example.atividadefinal.SQLite.MusicaDAO;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private MusicaDAO dao;
    private MusicaAdapter adapter;
    private final List<Musica> musicas = new ArrayList<>();
    private TextView txtVazio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = new MusicaDAO(this);
        adapter = new MusicaAdapter(musicas, new MusicaAdapter.Listener() {
            @Override
            public void onEditar(Musica musica) {
                abrirEdicao(musica);
            }

            @Override
            public void onExcluir(Musica musica) {
                confirmarExclusao(musica);
            }
        });

        RecyclerView rv = findViewById(R.id.recyclerView);
        txtVazio = findViewById(R.id.txtVazio);
        View btnAdicionar = findViewById(R.id.btnAdicionar);

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnAdicionar.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroMusica.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        recarregarLista();
    }

    private void abrirEdicao(Musica m) {
        Intent intent = new Intent(this, CadastroMusica.class);
        intent.putExtra(CadastroMusica.EXTRA_ID, m.getId());
        intent.putExtra(CadastroMusica.EXTRA_TITULO, m.getTitulo());
        intent.putExtra(CadastroMusica.EXTRA_ARTISTA, m.getArtista());
        intent.putExtra(CadastroMusica.EXTRA_ALBUM, m.getAlbum());
        intent.putExtra(CadastroMusica.EXTRA_ANO, m.getAno());
        startActivity(intent);
    }

    private void confirmarExclusao(Musica musica) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir música")
                .setMessage("Deseja excluir \"" + musica.getTitulo() + "\"?")
                .setPositiveButton("Excluir", (d, w) -> {
                    try {
                        dao.excluir(musica.getId());
                        recarregarLista();
                        Toast.makeText(this, "Música excluída", Toast.LENGTH_SHORT).show();
                    } catch (SQLException e) {
                        Toast.makeText(this, "Erro ao excluir", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void recarregarLista() {
        try {
            musicas.clear();
            musicas.addAll(dao.listar());
            adapter.notifyDataSetChanged();
            txtVazio.setVisibility(musicas.isEmpty() ? View.VISIBLE : View.GONE);
        } catch (SQLException e) {
            Toast.makeText(this, "Erro ao carregar os dados", Toast.LENGTH_SHORT).show();
        }
    }
}