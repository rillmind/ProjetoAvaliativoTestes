package main;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestePessoa {
    // Testes para a Regra 1: Nome com sobrenome
    @Test
    void testNomeCompostoValido() {
        assertDoesNotThrow(() -> {
            Pessoa pessoa = new Pessoa("Raul Holanda", 21);
            assertEquals("Raul Holanda", pessoa.getNome());
        });
    }

    @Test
    void testNomeSemSobrenomeLancaExcecao() {
        Exception excecao = assertThrows(Exception.class, () -> {
            new Pessoa("Raul", 21);
        });
        assertEquals("Deve ser informado o sobrenome", excecao.getMessage());
    }

    // Testes para a Regra 2: Tamanho do nome
    @Test
    void testNomeDeTamanhoValido() {
        assertDoesNotThrow(() -> new Pessoa("Raul Holanda", 21));
    }

    @Test
    void testNomeDeTamanhoInvalidoLancaExcecao() {
        Exception excecao = assertThrows(Exception.class, () -> {
            new Pessoa("Ra ul", 21);
        });
        assertEquals("Nome e sobrenome devem possuir mais do que 5 caracteres", excecao.getMessage());
    }

    // Testes para a Regra 3: Caracteres do nome
    @Test
    void testNomeComCaracteresValidos() {
        assertDoesNotThrow(() -> new Pessoa("Raul Holanda", 21));
    }

    @Test
    void testNomeComCaractereInvalidoLancaExcecao() {
        Exception excecao = assertThrows(Exception.class, () -> {
            new Pessoa("R4u1 H014nd4", 21);
        });
        assertEquals("Caractere inválido encontrado!", excecao.getMessage());
    }

    // Testes para a Regra 4: Idade
    @Test
    void testIdadeNegativaLancaExcecao() {
        Exception excecao = assertThrows(Exception.class, () -> {
            new Pessoa("Raul Holanda", -21);
        });
        assertEquals("Idade não pode ser negativa", excecao.getMessage());
    }

    @Test
    void testIdadeMaiorQueCemLancaExcecao() {
        Exception excecao = assertThrows(Exception.class, () -> {
            new Pessoa("Raul Holanda", 121);
        });
        assertEquals("Idade não pode ser maior que 100", excecao.getMessage());
    }

    @Test
    void testIdadeLimiteInferiorValido() {
        assertDoesNotThrow(() -> new Pessoa("Raul Holanda", 0));
    }

    @Test
    void testIdadeLimiteSuperiorValido() {
        assertDoesNotThrow(() -> new Pessoa("Raul Holanda", 100));
    }
}