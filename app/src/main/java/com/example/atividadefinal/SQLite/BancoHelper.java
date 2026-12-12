package com.example.atividadefinal.SQLite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {
    public static final String NOME_BANCO = "musicas.db";
    public static final int VERSAO = 1;
    public static final String TABELA = "musica";
    public static final String COL_ID = "id";
    public static final String COL_TITULO = "titulo";
    public static final String COL_ARTISTA = "artista";
    public static final String COL_ALBUM = "album";
    public static final String COL_ANO = "ano";

    public BancoHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABELA + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TITULO + " TEXT NOT NULL, "
                + COL_ARTISTA + " TEXT NOT NULL, "
                + COL_ALBUM + " TEXT, "
                + COL_ANO + " INTEGER)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA);
        onCreate(db);
    }
}
