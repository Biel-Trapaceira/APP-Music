package com.example.atividadefinal;

public class Musica {
    private int id;
    private String titulo;
    private String artista;
    private String album;
    private int ano;

    public String getTitulo() {
        return titulo;
    }

    public int getId() {
        return id;
    }

    public String getArtista() {
        return artista;
    }

    public String getAlbum() {
        return album;
    }

    public int getAno() {
        return ano;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

}
