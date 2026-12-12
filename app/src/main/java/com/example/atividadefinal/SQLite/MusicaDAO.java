package com.example.atividadefinal.SQLite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.example.atividadefinal.Musica;

import java.util.ArrayList;
import java.util.List;

public class MusicaDAO {
    private final BancoHelper helper;

    public MusicaDAO(Context context) {
        this.helper = new BancoHelper(context);
    }
    public void adicionar(Musica musica) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            ContentValues valores = new ContentValues();
            valores.put(BancoHelper.COL_TITULO, musica.getTitulo());
            valores.put(BancoHelper.COL_ARTISTA, musica.getArtista());
            valores.put(BancoHelper.COL_ALBUM, musica.getAlbum());
            valores.put(BancoHelper.COL_ANO, musica.getAno());

            long resultado = db.insert(BancoHelper.TABELA, null, valores);
            if (resultado == -1) {
                throw new SQLException("Falha ao inserir a Musica");
            }
        } finally {
            db.close();
        }
    }
    public List<Musica> listar() {
        List<Musica> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT id, titulo, artista, album, ano FROM musica "
                            + "ORDER BY artista COLLATE NOCASE ASC, titulo COLLATE NOCASE ASC",
                    null);
            while (cursor.moveToNext()) {
                Musica m = new Musica();
                m.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                m.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow("titulo")));
                m.setArtista(cursor.getString(cursor.getColumnIndexOrThrow("artista")));
                m.setAlbum(cursor.getString(cursor.getColumnIndexOrThrow("album")));
                m.setAno(cursor.getInt(cursor.getColumnIndexOrThrow("ano")));
                lista.add(m);
            }
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }
        return lista;
    }
    public void atualizar(Musica musica) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            ContentValues valores = new ContentValues();
            valores.put(BancoHelper.COL_TITULO, musica.getTitulo());
            valores.put(BancoHelper.COL_ARTISTA, musica.getArtista());
            valores.put(BancoHelper.COL_ALBUM, musica.getAlbum());
            valores.put(BancoHelper.COL_ANO, musica.getAno());

            int linhas = db.update(BancoHelper.TABELA, valores,
                    BancoHelper.COL_ID + " = ?",
                    new String[]{String.valueOf(musica.getId())});
            if (linhas == 0) {
                throw new SQLException("Registro não encontrado");
            }
        } finally {
            db.close();
        }
    }
    public void excluir(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            int linhas = db.delete(BancoHelper.TABELA,
                    BancoHelper.COL_ID + " = ?",
                    new String[]{String.valueOf(id)});
            if (linhas == 0) {
                throw new SQLException("Registro não encontrado");
            }
        } finally {
            db.close();
        }
    }
}