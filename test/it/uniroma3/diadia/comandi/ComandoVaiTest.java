package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.ambienti.Labirinto;

public class ComandoVaiTest {

	private Partita partita;
	private ComandoVai comandoVai;
	private Labirinto.LabirintoBuilder builder; // <-- TIPO AGGIORNATO

	@BeforeEach
	public void setUp() {
		this.comandoVai = new ComandoVai();
		this.builder = Labirinto.newBuilder(); // <-- ISTANZIAZIONE AGGIORNATA
	}

	@Test
	public void testVaiInLabirintoMonolocale() {
		Labirinto labirintoMonolocale = builder
				.addStanzaIniziale("Monolocale")
				.getLabirinto();
		
		this.partita = new Partita(labirintoMonolocale);
		
		this.comandoVai.setParametro("nord");
		this.comandoVai.esegui(this.partita, new IOConsole());
		
		assertEquals("Monolocale", this.partita.getLabirinto().getStanzaCorrente().getNome());
	}

	@Test
	public void testVaiInLabirintoBilocaleDirezioneCorretta() {
		Labirinto labirintoBilocale = builder
				.addStanzaIniziale("Salotto")
				.addStanza("Cucina")
				.addAdiacenza("Salotto", "Cucina", "nord")
				.getLabirinto();
		
		this.partita = new Partita(labirintoBilocale);
		
		this.comandoVai.setParametro("nord");
		this.comandoVai.esegui(this.partita, new IOConsole());
		
		assertEquals("Cucina", this.partita.getLabirinto().getStanzaCorrente().getNome());
	}

	@Test
	public void testVaiInLabirintoBilocaleDirezioneErrata() {
		Labirinto labirintoBilocale = builder
				.addStanzaIniziale("Salotto")
				.addStanza("Cucina")
				.addAdiacenza("Salotto", "Cucina", "nord")
				.getLabirinto();
		
		this.partita = new Partita(labirintoBilocale);
		
		this.comandoVai.setParametro("sud");
		this.comandoVai.esegui(this.partita, new IOConsole());
		
		assertEquals("Salotto", this.partita.getLabirinto().getStanzaCorrente().getNome());
	}

	@Test
	public void testVaiSenzaSpecificareDirezione() {
		Labirinto labirintoBilocale = builder
				.addStanzaIniziale("Salotto")
				.addStanza("Cucina")
				.addAdiacenza("Salotto", "Cucina", "nord")
				.getLabirinto();
		
		this.partita = new Partita(labirintoBilocale);
		
		this.comandoVai.setParametro(null);
		this.comandoVai.esegui(this.partita, new IOConsole());
		
		assertEquals("Salotto", this.partita.getLabirinto().getStanzaCorrente().getNome());
	}
}