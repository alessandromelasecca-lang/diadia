package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.IOConsole;
public class ComandoPosaTest {

	private Partita partita;
	private ComandoPosa comandoPosa;
	private Attrezzo attrezzo;

	@BeforeEach
	public void setUp() {
		partita = new Partita();
		comandoPosa = new ComandoPosa();
		attrezzo = new Attrezzo("martello", 2);
	}

	@Test
	public void testPosaAttrezzoPresenteInBorsa() {
		partita.getGiocatore().getBorsa().addAttrezzo(attrezzo);
		comandoPosa.setParametro("martello");
		comandoPosa.esegui(partita, new IOConsole());
		
		// Verifico che non sia più nella borsa
		assertFalse(partita.getGiocatore().getBorsa().hasAttrezzo("martello"));
		// Verifico che sia nella stanza
		assertTrue(partita.getLabirinto().getStanzaCorrente().hasAttrezzo("martello"));
	}
}