package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;

public abstract class AbstractPersonaggio {
	private String nome;
	private String presentazione;
	private boolean haSalutato;

	public AbstractPersonaggio(String nome, String presentaz) {
		this.nome = nome;
		this.presentazione = presentaz;
		this.haSalutato = false;
	}

	public String getNome() {
		return this.nome;
	}

	public boolean haSalutato() {
		return this.haSalutato;
	}

	public String saluta() {
		StringBuilder risposta = new StringBuilder("Ciao, io sono ");
		risposta.append(this.getNome()).append(".");
		if (!haSalutato) {
			risposta.append(" ").append(this.presentazione);
			this.haSalutato = true;
		} else {
			risposta.append(" Ci siamo gia' presentati!");
		}
		return risposta.toString();
	}

	/**
	 * Definisce l'azione specifica di interazione del personaggio
	 */
	public abstract String agisci(Partita partita);

	@Override
	public String toString() {
		return this.getNome();
	}
	public abstract String riceviRegalo(it.uniroma3.diadia.attrezzi.Attrezzo attrezzo, Partita partita);

}