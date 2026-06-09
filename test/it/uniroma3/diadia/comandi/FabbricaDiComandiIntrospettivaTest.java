package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FabbricaDiComandiIntrospettivaTest {

	private FabbricaDiComandi factory;

	@BeforeEach
	public void setUp() {
		this.factory = new FabbricaDiComandiIntrospettiva();
	}

	@Test
	public void testCostruisciComandoValido() {
		Comando comando = this.factory.costruisciComando("vai nord");
		assertNotNull(comando);
		// Verifica che l'oggetto sia effettivamente un'istanza di ComandoVai
		assertEquals("vai", comando.getNome());
		assertEquals("nord", comando.getParametro());
	}

	@Test
	public void testCostruisciComandoInvalido() {
		// "volare" non corrisponde a nessuna classe esistente (es. ComandoVolare non c'è)
		Comando comando = this.factory.costruisciComando("volare alto");
		assertNotNull(comando);
		// Deve catturare internamente la ClassNotFoundException e restituire un ComandoNonValido
		assertTrue(comando instanceof ComandoNonValido);
	}

	@Test
	public void testCostruisciComandoIstruzioneVuota() {
		Comando comando = this.factory.costruisciComando("");
		assertNotNull(comando);
		assertTrue(comando instanceof ComandoNonValido);
	}

	@Test
	public void testCostruisciComandoSoloSpazi() {
		Comando comando = this.factory.costruisciComando("   ");
		assertNotNull(comando);
		assertTrue(comando instanceof ComandoNonValido);
	}
}