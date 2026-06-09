package it.uniroma3.diadia.giocatore;

import it.uniroma3.diadia.Configurazione;

public class Giocatore {
	
	// La vecchia costante fissa (static final private int CFU_INIZIALI = 20;) è stata ELIMINATA!
	
	private int cfu;
	private Borsa borsa; 
	
	public Giocatore() {
		// Ora i CFU vengono letti dinamicamente dal file .properties
		this.cfu = Configurazione.getCFU();
		this.borsa = new Borsa();
	}
	
	public void setCfu(int cfu) {
		this.cfu = cfu;
	}
	
	public int getCfu() {
		return this.cfu;
	}
	
	public Borsa getBorsa() {
		return this.borsa;
	}
}