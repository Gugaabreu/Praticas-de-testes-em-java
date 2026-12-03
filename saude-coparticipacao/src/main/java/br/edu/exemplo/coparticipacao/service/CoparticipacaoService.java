package br.edu.exemplo.coparticipacao.service;

import br.edu.exemplo.coparticipacao.model.TipoPlano;

import org.springframework.stereotype.Service;

@Service
public class CoparticipacaoService {

    private static final double LIMITE_FRANQUIA_ANUAL = 1000.00;

    public double calcularPercentualCoparticipacao(TipoPlano plano, double franquiaAnualAcumulada) {
        if (franquiaAnualAcumulada > LIMITE_FRANQUIA_ANUAL) {
            return 0.0;
        }

        return switch (plano) {
            case BASICO -> 0.30;
            case EXECUTIVO -> 0.15;
            case PREMIUM -> 0.0;
        };
    }
}
