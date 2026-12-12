package com.example.atividadefinal.DadosValidos;

import com.example.atividadefinal.Musica;

import java.util.Calendar;

public class Validador {

    public static void validar(Musica m) throws ValidacaoException {
        if (m.getTitulo() == null || m.getTitulo().trim().isEmpty()) {
            throw new ValidacaoException("Informe o título da música");
        }
        if (m.getArtista() == null || m.getArtista().trim().isEmpty()) {
            throw new ValidacaoException("Informe o artista");
        }
        int anoAtual = Calendar.getInstance().get(Calendar.YEAR);
        if (m.getAno() < 1900 || m.getAno() > anoAtual) {
            throw new ValidacaoException("Ano deve estar entre 1900 e " + anoAtual);
        }
    }
}