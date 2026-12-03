package br.edu.exemplo.contratacao.service;

import br.edu.exemplo.contratacao.model.Candidato;
import br.edu.exemplo.contratacao.model.TipoContratacao;
import org.springframework.stereotype.Service;

@Service
public class ContratacaoService {

    public TipoContratacao avaliarContratacao(int idade) {

        if (idade < 16 || idade > 55) {
            return TipoContratacao.NAO_CONTRATAR;
        } else if (idade < 18) {
            return TipoContratacao.TEMPO_PARCIAL;
        } else {
            return TipoContratacao.TEMPO_INTEGRAL;
        }
    }
}
