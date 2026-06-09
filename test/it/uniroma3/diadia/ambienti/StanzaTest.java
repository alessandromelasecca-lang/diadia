package it.uniroma3.diadia.ambienti;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaTest {

	private Stanza stanzaVuota;
	private Stanza stanzaConAttrezzo;
	private Attrezzo osso;

	
	@BeforeEach
	public void setUp() {
		this.stanzaVuota = new Stanza("Stanza Vuota");
		this.stanzaConAttrezzo = new Stanza("Stanza con un attrezzo");
		this.osso = new Attrezzo("osso", 1);
		
		this.stanzaConAttrezzo.addAttrezzo(this.osso);
	}

	@Test
	public void testAddAttrezzo() {
		assertTrue(this.stanzaVuota.addAttrezzo(this.osso));
		assertTrue(this.stanzaVuota.hasAttrezzo("osso"));
	}

	@Test
	public void testRemoveAttrezzoEsistente() {
		assertTrue(this.stanzaConAttrezzo.removeAttrezzo(this.osso));
		assertFalse(this.stanzaConAttrezzo.hasAttrezzo("osso"));
	}

	@Test
	public void testRemoveAttrezzoInesistente() {
		Attrezzo spada = new Attrezzo("spada", 2);
		assertFalse(this.stanzaVuota.removeAttrezzo(spada));
	}
}