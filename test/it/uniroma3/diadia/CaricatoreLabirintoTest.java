package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;
import java.io.StringReader;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Direzione; // <-- NUOVO IMPORT

public class CaricatoreLabirintoTest {

	@Test
	public void testCaricaMonolocale() throws Exception {
		String labirintoMonolocale = 
			"Stanze: N10\n" +
			"Inizio: N10\n" +
			"Vincente: N10\n" +
			"Attrezzi: \n" +
			"Uscite: \n";
			
		CaricatoreLabirinto caricatore = new CaricatoreLabirinto(new StringReader(labirintoMonolocale));
		caricatore.carica();
		Labirinto lab = caricatore.getLabirinto();
		
		assertEquals("N10", lab.getStanzaCorrente().getNome());
		assertEquals("N10", lab.getStanzaVincente().getNome());
	}

	@Test
	public void testCaricaBilocale() throws Exception {
		String labirintoBilocale = 
			"Stanze: Atrio, Biblioteca\n" +
			"Inizio: Atrio\n" +
			"Vincente: Biblioteca\n" +
			"Attrezzi: osso 1 Atrio, libro 5 Biblioteca\n" +
			"Uscite: Atrio nord Biblioteca, Biblioteca sud Atrio\n";
			
		CaricatoreLabirinto caricatore = new CaricatoreLabirinto(new StringReader(labirintoBilocale));
		caricatore.carica();
		Labirinto lab = caricatore.getLabirinto();
		
		assertEquals("Atrio", lab.getStanzaCorrente().getNome());
		assertEquals("Biblioteca", lab.getStanzaVincente().getNome());
		
		assertTrue(lab.getStanzaCorrente().hasAttrezzo("osso"));
		// Modificato per usare l'enum Direzione al posto di "nord"
		assertEquals("Biblioteca", lab.getStanzaCorrente().getStanzaAdiacente(Direzione.NORD).getNome());
	}
}