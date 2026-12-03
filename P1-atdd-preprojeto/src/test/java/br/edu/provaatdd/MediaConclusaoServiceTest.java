package br.edu.provaatdd;

import br.edu.provaatdd.domain.Classificacao;
import br.edu.provaatdd.service.MediaConclusaoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MediaConclusaoServiceTest {

    private MediaConclusaoService service;

    @BeforeEach
    void setUp() {
        service = new MediaConclusaoService();
    }

    @Test
    void TresCursosExtrasParaMediasMaioresQue7() {
        // Arrange
        double media = 7.8;

        // Act
        Classificacao resultado = service.avaliarMedia(media);

        // Assert
        assertEquals(Classificacao.TRES_CURSOS_EXTRAS, resultado);
    }

    @Test
    void UmCursoExtraParaMediasMenoresQue7eMaioresQue6() {
        // Arrange
        double media = 6.5;

        // Act
        Classificacao resultado = service.avaliarMedia(media);

        // Assert
        assertEquals(Classificacao.UM_CURSO_EXTRA, resultado);
    }

    @Test
    void SemCursoExtraParaMediasMenoresQue6() {
        // Arrange
        double media = 5.25;

        // Act
        Classificacao resultado = service.avaliarMedia(media);

        // Assert
        assertEquals(Classificacao.SEM_CURSO_EXTRA, resultado);
    }

    @Test
    void deveConcederTresCursosExtrasParaNota8() {
        // Arrange
        double media = 8.00;

        // Act
        Classificacao resultado = service.avaliarMedia(media);

        // Assert
        assertEquals(Classificacao.TRES_CURSOS_EXTRAS, resultado);
    }

    @Test
    void deveConcederUmCursoExtraParaNota7() {
        // Arrange
        double media = 7.00;

        // Act
        Classificacao resultado = service.avaliarMedia(media);

        // Assert
        assertEquals(Classificacao.UM_CURSO_EXTRA, resultado);
    }

    @Test
    void naoDeveConcederCursoExtraParaNota5() {
        // Arrange
        double media = 5.00;

        // Act
        Classificacao resultado = service.avaliarMedia(media);

        // Assert
        assertEquals(Classificacao.SEM_CURSO_EXTRA, resultado);
    }
}