package br.edu.insper.desagil.aps2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CombinacaoTest {
    private List<Repeticao> repeticoes;
    private Combinacao c;

    @BeforeEach
    void setUp() {
        repeticoes = new ArrayList<>();
        c = new Combinacao(repeticoes);
    }

    @Test
    void constroi() {
        assertTrue(c.isOrtodoxa());
        assertSame(repeticoes, c.getRepeticoes());
        assertEquals(0, c.totalTempo());
        assertEquals(0, c.totalGolpe(123));
        assertEquals(0, c.totalGolpe(456));
    }

    @Test
    void trocaDuasVezes() {
        c.troca();
        assertFalse(c.isOrtodoxa());
        c.troca();
        assertTrue(c.isOrtodoxa());
    }

    @Test
    void umaRepeticao() {
        repeticoes.add(criaRepeticao(123, 1));
        assertEquals(1, c.totalTempo());
        assertEquals(1, c.totalGolpe(123));
        assertEquals(0, c.totalGolpe(456));
    }

    @Test
    void duasRepeticoesIguais() {
        repeticoes.add(criaRepeticao(456, 2));
        repeticoes.add(criaRepeticao(456, 2));
        assertEquals(4, c.totalTempo());
        assertEquals(0, c.totalGolpe(123));
        assertEquals(2, c.totalGolpe(456));
    }

    @Test
    void duasRepeticoesDiferentes() {
        repeticoes.add(criaRepeticao(123, 1));
        repeticoes.add(criaRepeticao(456, 2));
        assertEquals(3, c.totalTempo());
        assertEquals(1, c.totalGolpe(123));
        assertEquals(1, c.totalGolpe(456));
    }

    private Repeticao criaRepeticao(int id, int tempo) {
        Golpe golpe = mock(Golpe.class);
        when(golpe.getId()).thenReturn(id);

        Repeticao repeticao = mock(Repeticao.class);
        when(repeticao.getGolpe()).thenReturn(golpe);
        when(repeticao.getTempo()).thenReturn(tempo);
        return repeticao;
    }
}
