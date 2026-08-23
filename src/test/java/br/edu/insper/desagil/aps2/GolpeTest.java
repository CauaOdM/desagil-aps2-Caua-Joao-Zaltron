package br.edu.insper.desagil.aps2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GolpeTest {
    private Golpe g;

    @BeforeEach
    void setUp() {
        g = new Golpe(123, "Cruzado");
    }

    @Test
    void constroi() {
        assertEquals(123, g.getId());
        assertEquals("Cruzado", g.getDescricao());
    }

    @Test
    void mudaDescricao() {
        g.setDescricao("Gancho");
        assertEquals("Gancho", g.getDescricao());
    }
}
