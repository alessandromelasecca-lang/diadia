package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Cane extends AbstractPersonaggio {
	private static final String MESSAGGIO_CANE = "Grrr... Ti morde! (-1 CFU)";
	private static final String MESSAGGIO_REGALO_GRADITO = "Arf arf! Il cane apprezza e lascia cadere qualcosa dalla bocca.";
	private static final String MESSAGGIO_REGALO_SBAGLIATO = "Grrr! Non gli piace e ti morde! (-1 CFU)";
	
	private static final String CIBO_PREFERITO = "osso";
	private Attrezzo attrezzoDaLasciare;

	public Cane(String nome, String presentaz, Attrezzo attrezzoDaLasciare) {
		super(nome, presentaz);
		this.attrezzoDaLasciare = attrezzoDaLasciare;
	}

	@Override
	public String agisci(Partita partita) {
		int cfuAttuali = partita.getGiocatore().getCfu();
		partita.getGiocatore().setCfu(cfuAttuali - 1);
		return MESSAGGIO_CANE;
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
		if (attrezzo.getNome().equals(CIBO_PREFERITO)) {
			if (this.attrezzoDaLasciare != null) {
				partita.getStanzaCorrente().addAttrezzo(this.attrezzoDaLasciare);
				this.attrezzoDaLasciare = null;
			}
			return MESSAGGIO_REGALO_GRADITO;
		} else {
			partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
			return MESSAGGIO_REGALO_SBAGLIATO;
		}
	}
}