package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FabbricaDiComandiFisarmonicaTest {

	private FabbricaDiComandi factory;

	@BeforeEach
	public void setUp() {
		factory = new FabbricaDiComandiFisarmonica();
	}

	@Test
	public void testCostruisciComandoVaiConParametro() {
		Comando c = factory.costruisciComando("vai nord");
		assertEquals("vai", c.getNome());
		assertEquals("nord", c.getParametro());
	}

	@Test
	public void testCostruisciComandoSenzaParametro() {
		Comando c = factory.costruisciComando("fine");
		assertEquals("fine", c.getNome());
		assertNull(c.getParametro());
	}

	@Test
	public void testCostruisciComandoNonValido() {
		Comando c = factory.costruisciComando("pippo");
		assertEquals("ComandoNonValido", c.getNome());
	}
}
