package br.edu.exemplo.contratacao.service;

import br.edu.exemplo.contratacao.model.Candidato;
import br.edu.exemplo.contratacao.model.TipoContratacao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ContratacaoServiceTest {

    Candidato candidato1;
    Candidato candidato2;
    Candidato candidato3;
    Candidato candidato4;

    private ContratacaoService service;

    @BeforeEach
    void declararCandidato() {

        this.candidato1 = new Candidato("Johnny", 15);
        this.candidato2 = new Candidato("Mary", 20);
        this.candidato3 = new Candidato("Leonardo", 17);
        this.candidato4 = new Candidato("Juliano", 60);

        this.service = new ContratacaoService();

    }

    @Test
    void NaoDeveContratarPessoaCom15Anos() {
        // arrange
        int idade = candidato1.getIdade();

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // assert
        assertEquals(TipoContratacao.NAO_CONTRATAR, resultado);
    }

    @Test
    void deveContratarPessoaCom17AnosEmTempoParcial() {
        // Arrange
        int idade = candidato3.getIdade();

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.TEMPO_PARCIAL, resultado);
    }

    @Test
    void deveContratarPessoaCom20AnosEmTempoIntegral() {
        // Arrange
        int idade = candidato2.getIdade();

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.TEMPO_INTEGRAL, resultado);
    }

    @Test
    void naoDeveContratarPessoaCom60Anos() {
        // Arrange
        int idade = candidato4.getIdade();

        // Act
        TipoContratacao resultado = service.avaliarContratacao(idade);

        // Assert
        assertEquals(TipoContratacao.NAO_CONTRATAR, resultado);
    }
}
