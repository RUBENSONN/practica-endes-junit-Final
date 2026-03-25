package edu.GalindoPedrazaRuben.endes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorPasswordTest {


    ValidadorPassword validador = new ValidadorPassword();

    @Test
    void testPasswordValida() {

        assertTrue(validador.validar("Password123"), "Debería ser válida");
    }

    @Test
    void testPasswordCorta() {

        assertFalse(validador.validar("Pass1"), "Debería ser falsa por ser corta");
    }

    @Test
    void testPasswordSinNumero() {

        assertFalse(validador.validar("PasswordSinNum"), "Debería ser falsa por no tener números");
    }

    @Test
    void testPasswordSinMayuscula() {

        assertFalse(validador.validar("password123"), "Debería ser falsa por no tener mayúsculas");
    }

    @Test
    void testPasswordNula() {

        assertFalse(validador.validar(null), "Debería devolver false si es null");
    }
}
