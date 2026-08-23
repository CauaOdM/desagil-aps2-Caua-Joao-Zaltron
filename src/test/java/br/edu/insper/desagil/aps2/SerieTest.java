package br.edu.insper.desagil.aps2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SerieTest {
    private static final double DELTA = 0.000001;

    private Serie s;

    @BeforeEach
    void setUp() {
        s = new Serie();
    }

    @Test
    void constroi() {
        assertEquals(0, s.totalTempo());
        assertEquals(0, s.totalGolpe(123));
        assertEquals(0, s.totalGolpe(456));
        assertEquals(0, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(123), DELTA);
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(456), DELTA);
    }

    @Test
    void umGolpeTaxaZero() {
        s.adiciona(criaCombinacao(1, Map.of(123, 1)));
        assertEquals(1, s.totalTempo());
        assertEquals(1, s.totalGolpe(123));
        assertEquals(0, s.totalGolpe(456));
        assertEquals(0, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(0.0, s.taxaGolpe(123), DELTA);
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(456), DELTA);
    }

    @Test
    void umGolpeTaxaUm() {
        s.adiciona(criaCombinacao(2, Map.of(123, 1)));
        s.acertaGolpe(123);
        assertEquals(2, s.totalTempo());
        assertEquals(1, s.totalGolpe(123));
        assertEquals(0, s.totalGolpe(456));
        assertEquals(1, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(1.0, s.taxaGolpe(123), DELTA);
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(456), DELTA);
    }

    @Test
    void doisGolpesIguaisTaxaZero() {
        s.adiciona(criaCombinacao(3, Map.of(123, 1)));
        s.adiciona(criaCombinacao(4, Map.of(123, 1)));
        assertEquals(7, s.totalTempo());
        assertEquals(2, s.totalGolpe(123));
        assertEquals(0, s.totalGolpe(456));
        assertEquals(0, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(0.0, s.taxaGolpe(123), DELTA);
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(456), DELTA);
    }

    @Test
    void doisGolpesIguaisTaxaMeio() {
        s.adiciona(criaCombinacao(5, Map.of(123, 2)));
        s.acertaGolpe(123);
        assertEquals(5, s.totalTempo());
        assertEquals(2, s.totalGolpe(123));
        assertEquals(0, s.totalGolpe(456));
        assertEquals(1, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(0.5, s.taxaGolpe(123), DELTA);
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(456), DELTA);
    }

    @Test
    void doisGolpesIguaisTaxaUm() {
        s.adiciona(criaCombinacao(6, Map.of(123, 2)));
        s.acertaGolpe(123);
        s.acertaGolpe(123);
        assertEquals(6, s.totalTempo());
        assertEquals(2, s.totalGolpe(123));
        assertEquals(0, s.totalGolpe(456));
        assertEquals(2, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(1.0, s.taxaGolpe(123), DELTA);
        assertEquals(Double.POSITIVE_INFINITY, s.taxaGolpe(456), DELTA);
    }

    @Test
    void doisGolpesDiferentesTaxasZeroZero() {
        s.adiciona(criaCombinacao(1, Map.of(123, 1)));
        s.adiciona(criaCombinacao(2, Map.of(456, 1)));
        assertEquals(3, s.totalTempo());
        assertEquals(1, s.totalGolpe(123));
        assertEquals(1, s.totalGolpe(456));
        assertEquals(0, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(0.0, s.taxaGolpe(123), DELTA);
        assertEquals(0.0, s.taxaGolpe(456), DELTA);
    }

    @Test
    void doisGolpesDiferentesTaxasZeroUm() {
        s.adiciona(criaCombinacao(3, Map.of(123, 1, 456, 1)));
        s.acertaGolpe(456);
        assertEquals(3, s.totalTempo());
        assertEquals(1, s.totalGolpe(123));
        assertEquals(1, s.totalGolpe(456));
        assertEquals(0, s.acertosGolpe(123));
        assertEquals(1, s.acertosGolpe(456));
        assertEquals(0.0, s.taxaGolpe(123), DELTA);
        assertEquals(1.0, s.taxaGolpe(456), DELTA);
    }

    @Test
    void doisGolpesDiferentesTaxasUmZero() {
        s.adiciona(criaCombinacao(3, Map.of(123, 1, 456, 1)));
        s.acertaGolpe(123);
        assertEquals(3, s.totalTempo());
        assertEquals(1, s.totalGolpe(123));
        assertEquals(1, s.totalGolpe(456));
        assertEquals(1, s.acertosGolpe(123));
        assertEquals(0, s.acertosGolpe(456));
        assertEquals(1.0, s.taxaGolpe(123), DELTA);
        assertEquals(0.0, s.taxaGolpe(456), DELTA);
    }

    private Combinacao criaCombinacao(int tempo, Map<Integer, Integer> acertos) {
        Combinacao combinacao = mock(Combinacao.class);
        when(combinacao.totalTempo()).thenReturn(tempo);
        for (int id : acertos.keySet()) {
            when(combinacao.totalGolpe(id)).thenReturn(acertos.get(id));
        }
        return combinacao;
    }
}
