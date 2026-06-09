package it.uniroma3.diadia;

import it.uniroma3.diadia.comandi.*;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.ambienti.Labirinto;
import java.util.Scanner; // <-- NUOVO IMPORT

public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. But dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	

	private Partita partita;
	private IO io; 

	public DiaDia(Labirinto labirinto, IO io) {
	    this.io = io;
	    this.partita = new Partita(labirinto); 
	}
	
	public DiaDia(IO io) {
		this.io = io;
		this.partita = new Partita();
	}

	public void gioca() {
		String istruzione; 

		this.io.mostraMessaggio(MESSAGGIO_BENVENUTO); 
		do {
			istruzione = this.io.leggiRiga(); 
		} while (!processaIstruzione(istruzione));
	}   

	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire;
		FabbricaDiComandi factory = new FabbricaDiComandiIntrospettiva();		
		comandoDaEseguire = factory.costruisciComando(istruzione);
		comandoDaEseguire.esegui(this.partita,this.io);
		
		if (this.partita.vinta())
			this.io.mostraMessaggio("Hai vinto!");
		if (!this.partita.giocatoreIsVivo())
			this.io.mostraMessaggio("Hai esaurito i CFU...");
			
		return this.partita.isFinita();
	}
	

	public static void main(String[] args) {
		
		// ESERCIZIO 20: Apertura dello Scanner con la forma sintattica try-with-resource
		try (Scanner scanner = new Scanner(System.in)) {
			
			// Passiamo lo scanner al nuovo costruttore di IOConsole
			IO io = new IOConsole(scanner); 
			
			try {
				// 2. Istanziamo il caricatore passando il nome del file .txt
				CaricatoreLabirinto caricatore = new CaricatoreLabirinto("labirinto.txt");
				
				// 3. Avviamo la lettura e la costruzione del labirinto dal file
				caricatore.carica();
				
				// 4. Recuperiamo il labirinto appena generato dal builder
				Labirinto labirintoCariato = caricatore.getLabirinto();
				if (labirintoCariato == null) {
					labirintoCariato = caricatore.getLabirinto();
				}
				
				// 5. Creiamo la partita passando il labirinto personalizzato al costruttore di DiaDia
				DiaDia gioco = new DiaDia(labirintoCariato, io);
				
				// 6. Diamo il via al gioco!
				gioco.gioca();
				
			} catch (Exception e) {
				// Se qualcosa va storto nella lettura del file (es. file non trovato o scritto male)
				io.mostraMessaggio("Errore grave durante il caricamento del file del labirinto!");
				e.printStackTrace();
			}
			
		} // Lo scanner viene CHIUSO automaticamente qui alla fine del blocco try, senza chiusure premature!
	}
}