package br.edu.exemplo.seguranca.service;

import br.edu.exemplo.seguranca.model.ForcaSenha;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PasswordServiceTest {

    private PasswordService service;

    @BeforeEach
    void setUp() {
        service = new PasswordService();
    }

    // CT01 - Senha curta (6 caracteres), sem nenhum criterio -> FRACA por comprimento
    @Test
    void deveClassificarComoFracaQuandoSenhaTemMenosDeOitoCaracteres() {
        // Arrange
        String senha = "abc123";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }

    // CT02 - Senha curta (4 caracteres), mas com todos os 4 criterios -> comprimento ainda prevalece
    @Test
    void deveClassificarComoFracaMesmoAtendendoTodosOsCriteriosSeForCurta() {
        // Arrange
        String senha = "Ab1!";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }

    // CT03 - 8 caracteres, apenas minusculas (1 criterio) -> FRACA
    @Test
    void deveClassificarComoFracaComOitoCaracteresApenasMinusculas() {
        // Arrange
        String senha = "abcdefgh";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }

    // CT04 - 8 caracteres, minusculas + digito (2 criterios) -> MEDIA
    @Test
    void deveClassificarComoMediaComDoisCriteriosAtendidos() {
        // Arrange
        String senha = "abcdefg1";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.MEDIA, resultado);
    }

    // CT05 - 8 caracteres, maiuscula + minuscula + digito (3 criterios) -> FORTE
    @Test
    void deveClassificarComoForteComTresCriteriosAtendidos() {
        // Arrange
        String senha = "Abcdefg1";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FORTE, resultado);
    }

    // CT06 - 8 caracteres, os 4 criterios atendidos -> FORTE
    @Test
    void deveClassificarComoForteComOsQuatroCriteriosAtendidos() {
        // Arrange
        String senha = "Abcdef1!";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FORTE, resultado);
    }

    // CT07 - 8 caracteres, apenas maiusculas (1 criterio) -> FRACA
    @Test
    void deveClassificarComoFracaComOitoCaracteresApenasMaiusculas() {
        // Arrange
        String senha = "ABCDEFGH";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }

    // CT08 - 8 caracteres, apenas digitos (1 criterio) -> FRACA
    @Test
    void deveClassificarComoFracaComOitoCaracteresApenasDigitos() {
        // Arrange
        String senha = "12345678";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }

    // CT09 - 8 caracteres, apenas especiais (1 criterio) -> FRACA
    @Test
    void deveClassificarComoFracaComOitoCaracteresApenasEspeciais() {
        // Arrange
        String senha = "!@#$%^&*";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }

    // CT10 - Fronteira de comprimento: 7 caracteres com os 4 criterios -> FRACA (ainda curta)
    @Test
    void deveClassificarComoFracaQuandoSenhaTemSeteCaracteresMesmoComTodosOsCriterios() {
        // Arrange
        String senha = "Abcde1!";

        // Act
        ForcaSenha resultado = service.avaliarForca(senha);

        // Assert
        assertEquals(ForcaSenha.FRACA, resultado);
    }
}
