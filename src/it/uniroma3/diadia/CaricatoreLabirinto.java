package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import java.io.*;
import java.util.*;

public class CaricatoreLabirinto {

	private static final String STANZE_MARKER = "Stanze:";
	private static final String STANZE_BUIE_MARKER = "StanzeBuie:";
	private static final String STANZE_BLOCCATE_MARKER = "StanzeBloccate:";
	private static final String STANZE_MAGICHE_MARKER = "StanzeMagiche:";
	private static final String INIZIO_MARKER = "Inizio:";
	private static final String VINCENTE_MARKER = "Vincente:";
	private static final String ATTREZZI_MARKER = "Attrezzi:";
	private static final String MAGHI_MARKER = "Maghi:";
	private static final String CANI_MARKER = "Cani:";
	private static final String STREGHE_MARKER = "Streghe:";
	private static final String USCITE_MARKER = "Uscite:";

	private LineNumberReader reader;
	
	// ESERCIZIO 19: Tipo aggiornato a Labirinto.LabirintoBuilder
	private Labirinto.LabirintoBuilder builder;

	public CaricatoreLabirinto(String nomeFile) throws FileNotFoundException {
		this.reader = new LineNumberReader(new FileReader(nomeFile));
		// ESERCIZIO 19: Istanziazione tramite il nuovo metodo di fabbrica statico
		this.builder = Labirinto.newBuilder();
	}

	public CaricatoreLabirinto(Reader reader) {
		this.reader = new LineNumberReader(reader);
		// ESERCIZIO 19: Istanziazione tramite il nuovo metodo di fabbrica statico
		this.builder = Labirinto.newBuilder();
	}

	public void carica() throws Exception {
		try {
			this.leggiECreaStanze();
			this.leggiECreaStanzeBuie();
			this.leggiECreaStanzeMagiche();
			this.leggiECreaStanzeBloccate();
			this.leggiInizialeEVincente();
			this.leggiEImpostaAttrezzi();
			this.leggiEImpostaMaghi();
			this.leggiEImpostaCani();
			this.leggiEImpostaStreghe();
			this.leggiEImpostaUscite();
		} finally {
			try {
				if (reader != null)
					reader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	private String leggiRigaCheCominciaPer(String marcatore) throws Exception {
		String riga = this.reader.readLine();
		while (riga != null && !riga.startsWith(marcatore)) {
			riga = this.reader.readLine();
		}
		if (riga == null) {
			throw new Exception("Formato file non valido: marcatore " + marcatore + " non trovato");
		}
		return riga.substring(marcatore.length()).trim();
	}

	private List<String> separaStringheAlleVirgole(String stringa) {
		List<String> risultato = new LinkedList<>();
		Scanner scanner = new Scanner(stringa);
		scanner.useDelimiter(",");
		while (scanner.hasNext()) {
			risultato.add(scanner.next().trim());
		}
		scanner.close();
		return risultato;
	}

	private void leggiECreaStanze() throws Exception {
		String stanze = this.leggiRigaCheCominciaPer(STANZE_MARKER);
		for (String nomeStanza : separaStringheAlleVirgole(stanze)) {
			if (!nomeStanza.isEmpty()) this.builder.addStanza(nomeStanza);
		}
	}

	private void leggiECreaStanzeBuie() throws Exception {
		String stanzeBuie = this.leggiRigaCheCominciaPer(STANZE_BUIE_MARKER);
		for (String riga : separaStringheAlleVirgole(stanzeBuie)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addStanzaBuia(scanner.next(), scanner.next());
			}
		}
	}

	private void leggiECreaStanzeMagiche() throws Exception {
		String stanzeMagiche = this.leggiRigaCheCominciaPer(STANZE_MAGICHE_MARKER);
		for (String riga : separaStringheAlleVirgole(stanzeMagiche)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addStanzaMagica(scanner.next(), scanner.nextInt());
			}
		}
	}

	private void leggiECreaStanzeBloccate() throws Exception {
		String stanzeBloccate = this.leggiRigaCheCominciaPer(STANZE_BLOCCATE_MARKER);
		for (String riga : separaStringheAlleVirgole(stanzeBloccate)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addStanzaBloccata(scanner.next(), scanner.next(), scanner.next());
			}
		}
	}

	private void leggiInizialeEVincente() throws Exception {
		String inizio = this.leggiRigaCheCominciaPer(INIZIO_MARKER);
		this.builder.addStanzaIniziale(inizio);
		String vincente = this.leggiRigaCheCominciaPer(VINCENTE_MARKER);
		this.builder.addStanzaVincente(vincente);
	}

	private void leggiEImpostaAttrezzi() throws Exception {
		String attrezzi = this.leggiRigaCheCominciaPer(ATTREZZI_MARKER);
		for (String riga : separaStringheAlleVirgole(attrezzi)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addAttrezzoAStanza(scanner.next(), scanner.next(), scanner.nextInt());
			}
		}
	}

	private void leggiEImpostaMaghi() throws Exception {
		String maghi = this.leggiRigaCheCominciaPer(MAGHI_MARKER);
		for (String riga : separaStringheAlleVirgole(maghi)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addMago(scanner.next(), scanner.next(), scanner.next(), scanner.next(), scanner.nextInt());
			}
		}
	}

	private void leggiEImpostaCani() throws Exception {
		String cani = this.leggiRigaCheCominciaPer(CANI_MARKER);
		for (String riga : separaStringheAlleVirgole(cani)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addCane(scanner.next(), scanner.next(), scanner.next(), scanner.next(), scanner.next(), scanner.nextInt());
			}
		}
	}

	private void leggiEImpostaStreghe() throws Exception {
		String streghe = this.leggiRigaCheCominciaPer(STREGHE_MARKER);
		for (String riga : separaStringheAlleVirgole(streghe)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addStrega(scanner.next(), scanner.next(), scanner.next());
			}
		}
	}

	private void leggiEImpostaUscite() throws Exception {
		String uscite = this.leggiRigaCheCominciaPer(USCITE_MARKER);
		for (String riga : separaStringheAlleVirgole(uscite)) {
			try (Scanner scanner = new Scanner(riga)) {
				if (scanner.hasNext()) this.builder.addAdiacenza(scanner.next(), scanner.next(), scanner.next());
			}
		}
	}

	public Labirinto getLabirinto() {
		return this.builder.getLabirinto();
	}
}