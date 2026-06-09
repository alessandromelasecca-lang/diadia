package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import it.uniroma3.diadia.ambienti.Labirinto;

public class DiaDiaTest {

	@Test
	public void testPartitaConComandoFine() {
		List<String> comandiDaEseguire = new ArrayList<>();
		comandiDaEseguire.add("fine"); 
		
		IOSimulator io = new IOSimulator(comandiDaEseguire);
		DiaDia gioco = new DiaDia(io);
		gioco.gioca();
		
		assertFalse(io.getMessaggiProdotti().isEmpty());
	}

	@Test
	public void testPartitaConComandoVai() {
		List<String> comandi = new ArrayList<>();
		comandi.add("vai nord");
		comandi.add("fine");
		
		IOSimulator io = new IOSimulator(comandi);
		DiaDia gioco = new DiaDia(io);
		gioco.gioca();
		
		assertFalse(io.getMessaggiProdotti().isEmpty());
	}

	@Test
	public void testSimulazioneComandiMultipli() {
		Labirinto labirintoCustom = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Biblioteca")
				.addAdiacenza("Atrio", "Biblioteca", "nord")
				.addAttrezzo("chiave", 1)
				.getLabirinto();

		List<String> comandi = new ArrayList<>();
		comandi.add("prendi chiave");
		comandi.add("vai nord");

		IOSimulator io = new IOSimulator(comandi);
		DiaDia gioco = new DiaDia(labirintoCustom, io);
		gioco.gioca();

		List<String> messaggiDopoPrendi = io.getMessaggiDellaRigaLetta(1);
		assertFalse(messaggiDopoPrendi.isEmpty());
		assertTrue(messaggiDopoPrendi.toString().contains("chiave"));
	}
	
	@Test
	public void testPartitaCfuTerminati() {
		Labirinto labirintoCustom = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanza("Corridoio")
				.addAdiacenza("Atrio", "Corridoio", "nord")
				.addAdiacenza("Corridoio", "Atrio", "sud")
				.getLabirinto();

		List<String> comandi = new ArrayList<>();
		for (int i = 0; i < 22; i++) {
			comandi.add(i % 2 == 0 ? "vai nord" : "vai sud");
		}
		
		IOSimulator io = new IOSimulator(comandi);
		DiaDia gioco = new DiaDia(labirintoCustom, io);
		gioco.gioca();
		
		assertTrue(io.getMessaggiProdotti().toString().contains("Hai esaurito i CFU!"));
	}
}