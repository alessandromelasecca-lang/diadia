package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaBuiaTest {

	private StanzaBuia stanza;
	private Attrezzo lanterna;

	@BeforeEach
	public void setUp() {
		// La stanza richiede un attrezzo chiamato "lanterna" per illuminarsi
		stanza = new StanzaBuia("Cantina", "lanterna");
		lanterna = new Attrezzo("lanterna", 1);
	}

	@Test
	public void testGetDescrizioneSenzaAttrezzo() {
		// Senza lanterna, deve restituire la stringa di buio pesto
		assertEquals("qui c'è un buio pesto", stanza.getDescrizione());
	}

	@Test
	public void testGetDescrizioneConAttrezzo() {
		// Aggiungiamo la lanterna
		stanza.addAttrezzo(lanterna);
		// Ora la descrizione non deve più essere "buio pesto" (cerchiamo se c'è il nome della stanza)
		assertNotEquals("qui c'è un buio pesto", stanza.getDescrizione());
		assertTrue(stanza.getDescrizione().contains("Cantina"));
	}
}