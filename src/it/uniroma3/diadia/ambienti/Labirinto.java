package it.uniroma3.diadia.ambienti;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.Mago;
import it.uniroma3.diadia.personaggi.Cane;
import it.uniroma3.diadia.personaggi.Strega;
import java.util.HashMap;
import java.util.Map;

public class Labirinto {
	private Stanza corrente;
	private Stanza vincente;
	
	public Labirinto() {
		creaStanze();
	}
	
	// ESERCIZIO 19: Il costruttore diventa PRIVATO. Solo il Builder nidificato può usarlo!
	private Labirinto(boolean inizializzaDefault) {
		if (inizializzaDefault) {
			creaStanze();
		}
	}
	
	// Metodo factory statico per ottenere il Builder
	public static LabirintoBuilder newBuilder() {
		return new LabirintoBuilder();
	}
	
	private void creaStanze() {
		Attrezzo lanterna = new Attrezzo("lanterna", 3);
		Attrezzo osso = new Attrezzo("osso", 1);
    	
		Stanza atrio = new Stanza("Atrio");
		Stanza aulaN11 = new Stanza("Aula N11");
		Stanza aulaN10 = new Stanza("Aula N10");
		Stanza laboratorio = new Stanza("Laboratorio Campus");
		Stanza biblioteca = new Stanza("Biblioteca");
		
		atrio.impostaStanzaAdiacente(Direzione.NORD, biblioteca);
		atrio.impostaStanzaAdiacente(Direzione.EST, aulaN11);
		atrio.impostaStanzaAdiacente(Direzione.SUD, aulaN10);
		atrio.impostaStanzaAdiacente(Direzione.OVEST, laboratorio);
		
		aulaN11.impostaStanzaAdiacente(Direzione.EST, laboratorio);
		aulaN11.impostaStanzaAdiacente(Direzione.OVEST, atrio);
		
		aulaN10.impostaStanzaAdiacente(Direzione.NORD, atrio);
		aulaN10.impostaStanzaAdiacente(Direzione.EST, aulaN11);
		aulaN10.impostaStanzaAdiacente(Direzione.OVEST, laboratorio);
		
		laboratorio.impostaStanzaAdiacente(Direzione.EST, atrio);
		laboratorio.impostaStanzaAdiacente(Direzione.OVEST, aulaN11);
		
		biblioteca.impostaStanzaAdiacente(Direzione.SUD, atrio);

		aulaN11.addAttrezzo(lanterna);
		atrio.addAttrezzo(osso);

		this.corrente = atrio;  
		this.vincente = biblioteca;
	}
	
	public Stanza getStanzaCorrente() {
		return this.corrente;
	}
	
	public void setStanzaCorrente(Stanza corrente) {
		this.corrente = corrente;
	}
	
	public Stanza getStanzaVincente() {
		return this.vincente;
	}

	public void setStanzaVincente(Stanza vincente) {
		this.vincente = vincente;
	}

	// ==========================================
	// CLASSE NIDIFICATA STATICA (Esercizio 19)
	// ==========================================
	public static class LabirintoBuilder {

		private Labirinto labirinto;
		private Map<String, Stanza> stanze;
		private Stanza ultimaStanzaAggiunta;

		public LabirintoBuilder() {
			this.labirinto = new Labirinto(false); // Chiama il costruttore privato di Labirinto
			this.stanze = new HashMap<>();
		}

		public Labirinto getLabirinto() {
			return this.labirinto;
		}

		public LabirintoBuilder addStanzaIniziale(String nome) {
			Stanza s = this.stanze.get(nome);
			if (s == null) {
				s = new Stanza(nome);
				this.stanze.put(nome, s);
			}
			this.labirinto.setStanzaCorrente(s);
			this.ultimaStanzaAggiunta = s;
			return this;
		}

		public LabirintoBuilder addStanzaVincente(String nome) {
			Stanza s = this.stanze.get(nome);
			if (s == null) {
				s = new Stanza(nome);
				this.stanze.put(nome, s);
			}
			this.labirinto.setStanzaVincente(s);
			this.ultimaStanzaAggiunta = s;
			return this;
		}

		public LabirintoBuilder addStanza(String nome) {
			Stanza s = this.stanze.get(nome);
			if (s == null) {
				s = new Stanza(nome);
				this.stanze.put(nome, s);
			}
			this.ultimaStanzaAggiunta = s;
			return this;
		}

		public LabirintoBuilder addStanzaMagica(String nome, int soglia) {
			Stanza s = this.stanze.get(nome);
			if (s == null) {
				s = new StanzaMagica(nome, soglia);
				this.stanze.put(nome, s);
			}
			this.ultimaStanzaAggiunta = s;
			return this;
		}

		public LabirintoBuilder addStanzaBuia(String nome, String attrezzoPerVedere) {
			Stanza s = this.stanze.get(nome);
			if (s == null) {
				s = new StanzaBuia(nome, attrezzoPerVedere);
				this.stanze.put(nome, s);
			}
			this.ultimaStanzaAggiunta = s;
			return this;
		}

		public LabirintoBuilder addStanzaBloccata(String nome, String direzioneBloccata, String attrezzoSbloccante) {
			Stanza s = this.stanze.get(nome);
			if (s == null) {
				Direzione dir = Direzione.valueOf(direzioneBloccata.toUpperCase());
				s = new StanzaBloccata(nome, dir, attrezzoSbloccante);
				this.stanze.put(nome, s);
			}
			this.ultimaStanzaAggiunta = s;
			return this;
		}

		// CORREZIONE: Invertiti i parametri "direzione" e "destinazione" per matchare il parser
		public LabirintoBuilder addAdiacenza(String partenza, String direzione, String destinazione) {
			Stanza p = this.stanze.get(partenza);
			Stanza d = this.stanze.get(destinazione);
			if (p != null && d != null) {
				Direzione dir = Direzione.valueOf(direzione.toUpperCase());
				p.impostaStanzaAdiacente(dir, d);
			}
			return this;
		}

		public LabirintoBuilder addAttrezzo(String nome, int peso) {
			if (this.ultimaStanzaAggiunta != null) {
				this.ultimaStanzaAggiunta.addAttrezzo(new Attrezzo(nome, peso));
			}
			return this;
		}

		public LabirintoBuilder addAttrezzoAStanza(String nomeStanza, String nomeAttrezzo, int peso) {
			Stanza s = this.stanze.get(nomeStanza);
			if (s != null) {
				s.addAttrezzo(new Attrezzo(nomeAttrezzo, peso));
			}
			return this;
		}

		public LabirintoBuilder addMago(String nomeStanza, String nome, String presentazione, String nomeAttrezzo, int peso) {
			Stanza s = this.stanze.get(nomeStanza);
			if (s != null) {
				s.setPersonaggio(new Mago(nome, presentazione, new Attrezzo(nomeAttrezzo, peso)));
			}
			return this;
		}

		public LabirintoBuilder addCane(String nomeStanza, String nome, String presentazione, String ciboPreferito, String nomeAttrezzo, int peso) {
			Stanza s = this.stanze.get(nomeStanza);
			if (s != null) {
				s.setPersonaggio(new Cane(nome, ciboPreferito, new Attrezzo(nomeAttrezzo, peso)));
			}
			return this;
		}

		public LabirintoBuilder addStrega(String nomeStanza, String nome, String presentazione) {
			Stanza s = this.stanze.get(nomeStanza);
			if (s != null) {
				s.setPersonaggio(new Strega(nome, presentazione));
			}
			return this;
		}
	}
}