package com.example.atividadefinal;

import android.database.SQLException;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.atividadefinal.DadosValidos.ValidacaoException;
import com.example.atividadefinal.DadosValidos.Validador;
import com.example.atividadefinal.SQLite.MusicaDAO;
import com.google.android.material.appbar.MaterialToolbar;

public class CadastroMusica extends AppCompatActivity {

    public static final String EXTRA_ID = "id";
    public static final String EXTRA_TITULO = "titulo";
    public static final String EXTRA_ARTISTA = "artista";
    public static final String EXTRA_ALBUM = "album";
    public static final String EXTRA_ANO = "ano";

    private MusicaDAO dao;
    private EditText edtTitulo, edtArtista, edtAlbum, edtAno;
    private int idEdicao = -1;   // -1 = cadastro novo

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        dao = new MusicaDAO(this);
        edtTitulo = findViewById(R.id.edtTitulo);
        edtArtista = findViewById(R.id.edtArtista);
        edtAlbum = findViewById(R.id.edtAlbum);
        edtAno = findViewById(R.id.edtAno);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        idEdicao = getIntent().getIntExtra(EXTRA_ID, -1);
        if (idEdicao != -1) {
            toolbar.setTitle("Editar música");
            // só preenche na primeira abertura; ao girar, o Android restaura o que foi digitado
            if (savedInstanceState == null) {
                edtTitulo.setText(getIntent().getStringExtra(EXTRA_TITULO));
                edtArtista.setText(getIntent().getStringExtra(EXTRA_ARTISTA));
                edtAlbum.setText(getIntent().getStringExtra(EXTRA_ALBUM));
                edtAno.setText(String.valueOf(getIntent().getIntExtra(EXTRA_ANO, 0)));
            }
        }

        btnSalvar.setOnClickListener(v -> salvar());
        btnCancelar.setOnClickListener(v -> finish());
    }

    private void salvar() {
        try {
            Musica m = new Musica();
            m.setTitulo(edtTitulo.getText().toString().trim());
            m.setArtista(edtArtista.getText().toString().trim());
            m.setAlbum(edtAlbum.getText().toString().trim());

            String anoTexto = edtAno.getText().toString().trim();
            if (anoTexto.isEmpty()) {
                throw new ValidacaoException("Informe o ano");
            }
            try {
                m.setAno(Integer.parseInt(anoTexto));
            } catch (NumberFormatException e) {
                throw new ValidacaoException("Ano inválido");
            }

            Validador.validar(m);

            if (idEdicao != -1) {
                m.setId(idEdicao);
                dao.atualizar(m);
                Toast.makeText(this, "Música atualizada!", Toast.LENGTH_SHORT).show();
            } else {
                dao.adicionar(m);
                Toast.makeText(this, "Música salva!", Toast.LENGTH_SHORT).show();
            }
            finish();
        } catch (ValidacaoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        } catch (SQLException e) {
            Toast.makeText(this, "Erro ao salvar no banco", Toast.LENGTH_SHORT).show();
        }
    }
}