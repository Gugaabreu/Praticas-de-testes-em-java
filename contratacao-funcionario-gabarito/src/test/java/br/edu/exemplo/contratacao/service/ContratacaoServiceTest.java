package br.edu.exemplo.contratacao.service;

import br.edu.exemplo.contratacao.model.TipoContratacao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ContratacaoServiceTest {

    private ContratacaoService service;

    @BeforeEach
    void setUp() {
        service = new ContratacaoService();
    }

    @Test
    void naoDeveContratarPessoaCom15Anos() {
        // Arrange
        int idade = 15;

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.NAO_CONTRATAR, resultado);
    }

    @Test
    void deveContratarPessoaCom16AnosEmTempoParcial() {
        // Arrange
        int idade = 16;

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.TEMPO_PARCIAL, resultado);
    }

    @Test
    void deveContratarPessoaCom17AnosEmTempoParcial() {
        // Arrange
        int idade = 17;

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.TEMPO_PARCIAL, resultado);
    }

    @Test
    void deveContratarPessoaCom18AnosEmTempoIntegral() {
        // Arrange
        int idade = 18;

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.TEMPO_INTEGRAL, resultado);
    }

    @Test
    void deveContratarPessoaCom55AnosEmTempoIntegral() {
        // Arrange
        int idade = 55;

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.TEMPO_INTEGRAL, resultado);
    }

    @Test
    void naoDeveContratarPessoaCom56Anos() {
        // Arrange
        int idade = 56;

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.NAO_CONTRATAR, resultado);
    }
}
