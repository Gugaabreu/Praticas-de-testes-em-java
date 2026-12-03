package br.edu.exemplo.coparticipacao.service;

import br.edu.exemplo.coparticipacao.model.TipoPlano;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoparticipacaoServiceTest {

    private static final double DELTA = 0.0001;

    private CoparticipacaoService service;

    @BeforeEach
    void setUp() {
        service = new CoparticipacaoService();
    }

    // CT01 - Plano Basico dentro da franquia -> 30%
    @Test
    void deveCobrarTrintaPorCentoParaPlanoBasicoDentroDaFranquia() {
        // Arrange
        TipoPlano plano = TipoPlano.BASICO;
        double franquiaAcumulada = 200.00;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.30, resultado, DELTA);
    }

    // CT02 - Plano Executivo dentro da franquia -> 15%
    @Test
    void deveCobrarQuinzePorCentoParaPlanoExecutivoDentroDaFranquia() {
        // Arrange
        TipoPlano plano = TipoPlano.EXECUTIVO;
        double franquiaAcumulada = 200.00;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.15, resultado, DELTA);
    }

    // CT03 - Plano Premium dentro da franquia -> isento (0%)
    @Test
    void deveSerIsentoParaPlanoPremiumDentroDaFranquia() {
        // Arrange
        TipoPlano plano = TipoPlano.PREMIUM;
        double franquiaAcumulada = 200.00;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    // CT04 - Franquia exatamente no limite (R$ 1.000,00) ainda NAO esta ultrapassada -> mantem 30%
    @Test
    void deveManterTrintaPorCentoQuandoFranquiaEstaExatamenteNoLimite() {
        // Arrange
        TipoPlano plano = TipoPlano.BASICO;
        double franquiaAcumulada = 1000.00;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.30, resultado, DELTA);
    }

    // CT05 - Franquia ultrapassada (R$ 1.000,01) para plano Basico -> cai para 0%
    @Test
    void deveZerarCoparticipacaoDoPlanoBasicoQuandoFranquiaForUltrapassada() {
        // Arrange
        TipoPlano plano = TipoPlano.BASICO;
        double franquiaAcumulada = 1000.01;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    // CT06 - Franquia ultrapassada para plano Executivo -> cai para 0%
    @Test
    void deveZerarCoparticipacaoDoPlanoExecutivoQuandoFranquiaForUltrapassada() {
        // Arrange
        TipoPlano plano = TipoPlano.EXECUTIVO;
        double franquiaAcumulada = 1500.00;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    // CT07 - Franquia ultrapassada para plano Premium -> permanece 0% (ja era isento)
    @Test
    void deveManterIsencaoDoPlanoPremiumMesmoComFranquiaUltrapassada() {
        // Arrange
        TipoPlano plano = TipoPlano.PREMIUM;
        double franquiaAcumulada = 1500.00;

        // Act
        double resultado = service.calcularPercentualCoparticipacao(plano, franquiaAcumulada);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }
}
