package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.IOConsole;
public class ComandoPrendiTest {

	private Partita partita;
	private ComandoPrendi comandoPrendi;
	private Attrezzo attrezzo;

	@BeforeEach
	public void setUp() {
		partita = new Partita();
		comandoPrendi = new ComandoPrendi();
		attrezzo = new Attrezzo("martello", 2);
	}

	@Test
	public void testPrendiAttrezzoPresente() {
		partita.getLabirinto().getStanzaCorrente().addAttrezzo(attrezzo);
		comandoPrendi.setParametro("martello");
		comandoPrendi.esegui(partita, new IOConsole());
		
		// Verifico che sia nella borsa
		assertTrue(partita.getGiocatore().getBorsa().hasAttrezzo("martello"));
		// Verifico che non sia più nella stanza
		assertFalse(partita.getLabirinto().getStanzaCorrente().hasAttrezzo("martello"));
	}

	@Test
	public void testPrendiAttrezzoNonPresente() {
		comandoPrendi.setParametro("chiave");
		comandoPrendi.esegui(partita, new IOConsole());
		
		// Verifico che la borsa sia vuota
		assertFalse(partita.getGiocatore().getBorsa().hasAttrezzo("chiave"));
	}
}
