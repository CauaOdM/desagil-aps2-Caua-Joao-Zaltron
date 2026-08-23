package br.edu.insper.desagil.aps2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class RepeticaoTest {
    private Golpe golpe;
    private Repeticao r;

    @BeforeEach
    void setUp() {
        golpe = mock(Golpe.class);
        r = new Repeticao(golpe, true);
    }

    @Test
    void constroi() {
        assertSame(golpe, r.getGolpe());
        assertTrue(r.isPotencia());
        assertEquals(1, r.getTempo());
    }

    @Test
    void naoDiminui() {
        r.diminui();
        assertEquals(1, r.getTempo());
    }

    @Test
    void aumentaDiminui() {
        r.aumenta();
        assertEquals(2, r.getTempo());
        r.diminui();
        assertEquals(1, r.getTempo());
    }
}
