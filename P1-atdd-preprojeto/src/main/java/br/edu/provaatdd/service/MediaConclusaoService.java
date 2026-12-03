package br.edu.provaatdd.service;

import br.edu.provaatdd.domain.Classificacao;

public class MediaConclusaoService {

    /* RED
    public Classificacao avaliarMedia(double media){
        if (media >= 7.00) {
            return Classificacao.TRES_CURSOS_EXTRAS;
        } else if (media > 6.00 || media <= 7.00) {
            return Classificacao.UM_CURSO_EXTRA;
        } else if (media < 6) {
            return Classificacao.SEM_CURSO_EXTRA;
        }
        return null;
    } */

    // Green e Blue
    public Classificacao avaliarMedia(double media) {

        if (media > 7.00) {
            return Classificacao.TRES_CURSOS_EXTRAS;
        } else if (media >= 6.00) {
            return Classificacao.UM_CURSO_EXTRA;
        } else {
            return Classificacao.SEM_CURSO_EXTRA;
        }
    }
}
