package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.ambienti.Direzione; // <-- NUOVO IMPORT
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Strega extends AbstractPersonaggio {
	private static final String MESSAGGIO_SALUTATA = "Solo perche' mi hai salutato, non ti mando in un posto sfigato!";
	private static final String MESSAGGIO_NON_SALUTATA = "Sei proprio un maleducato, vai a farti un giro!";
	private static final String MESSAGGIO_REGALO = "AHAHAH! Che sciocco, me lo tengo io!";

	public Strega(String nome, String presentaz) {
		super(nome, presentaz);
	}

	@Override
	public String agisci(Partita partita) {
		String msg;
		Stanza stanzaCorrente = partita.getStanzaCorrente();
		Stanza stanzaDestinazione = null;

		if (this.haSalutato()) {
			int maxAttrezzi = -1;
			// Modificato da String a Direzione
			for (Direzione dir : stanzaCorrente.getDirezioni()) {
				Stanza adiacente = stanzaCorrente.getStanzaAdiacente(dir);
				if (adiacente != null && adiacente.getAttrezzi().size() > maxAttrezzi) {
					maxAttrezzi = adiacente.getAttrezzi().size();
					stanzaDestinazione = adiacente;
				}
			}
			msg = MESSAGGIO_SALUTATA;
		} else {
			int minAttrezzi = Integer.MAX_VALUE;
			// Modificato da String a Direzione
			for (Direzione dir : stanzaCorrente.getDirezioni()) {
				Stanza adiacente = stanzaCorrente.getStanzaAdiacente(dir);
				if (adiacente != null && adiacente.getAttrezzi().size() < minAttrezzi) {
					minAttrezzi = adiacente.getAttrezzi().size();
					stanzaDestinazione = adiacente;
				}
			}
			msg = MESSAGGIO_NON_SALUTATA;
		}

		if (stanzaDestinazione != null) {
			partita.getLabirinto().setStanzaCorrente(stanzaDestinazione);
		}
		return msg;
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
		return MESSAGGIO_REGALO;
	}
}