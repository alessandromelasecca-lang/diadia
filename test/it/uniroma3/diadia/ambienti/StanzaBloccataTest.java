package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaBloccataTest {

	private StanzaBloccata stanza;
	private Stanza stanzaAdiacente;
	private Attrezzo chiave;

	@BeforeEach
	public void setUp() {
		// Stanza bloccata a NORD, si sblocca con "passepartout"
		// SOSTITUITO "nord" CON Direzione.NORD
		stanza = new StanzaBloccata("Prigione", Direzione.NORD, "passepartout");
		stanzaAdiacente = new Stanza("Uscita");
		stanza.impostaStanzaAdiacente(Direzione.NORD, stanzaAdiacente);
		
		chiave = new Attrezzo("passepartout", 1);
	}

	@Test
	public void testGetStanzaAdiacenteDirezioneBloccataSenzaAttrezzo() {
		// Se provo ad andare a NORD senza chiave, resto nella stessa stanza
		assertEquals(stanza, stanza.getStanzaAdiacente(Direzione.NORD));
	}

	@Test
	public void testGetStanzaAdiacenteDirezioneBloccataConAttrezzo() {
		// Metto la chiave nella stanza
		stanza.addAttrezzo(chiave);
		// Ora devo poter passare e ricevere l'istanza di stanzaAdiacente
		assertEquals(stanzaAdiacente, stanza.getStanzaAdiacente(Direzione.NORD));
	}
}