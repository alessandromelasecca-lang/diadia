package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LabirintoTest {

	private Labirinto labirinto;
	private Stanza altraStanza;

	@BeforeEach
	public void setUp() {
		this.labirinto = new Labirinto();
		this.altraStanza = new Stanza("Altra Stanza");
	}

	@Test
	public void testGetStanzaCorrenteIniziale() {
		assertEquals("Atrio", this.labirinto.getStanzaCorrente().getNome());
	}

	@Test
	public void testGetStanzaVincente() {
		assertEquals("Biblioteca", this.labirinto.getStanzaVincente().getNome());
	}

	@Test
	public void testSetStanzaCorrente() {
		this.labirinto.setStanzaCorrente(this.altraStanza);
		assertEquals(this.altraStanza, this.labirinto.getStanzaCorrente());
	}
}
