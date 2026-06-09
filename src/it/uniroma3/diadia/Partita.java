package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

/**
 * Questa classe modella una partita del gioco
 *
 * @author  docente di POO
 * @see Stanza
 * @version base
 */
public class Partita {

	private boolean finita;
	private Labirinto labirinto;
	private Giocatore giocatore;
	
	public Partita(){
		this.labirinto = new Labirinto();
		this.giocatore = new Giocatore();
		this.finita = false;	
	}

    // NUOVO COSTRUTTORE PER IL BUILDER (Esercizio 6)
    public Partita(Labirinto labirinto){
        this.labirinto = labirinto;
        this.giocatore = new Giocatore();
        this.finita = false;    
    }

    // NUOVO METODO SETTER (Esercizio 6)
    public void setLabirinto(Labirinto labirinto) {
        this.labirinto = labirinto;
    }
    
	public Labirinto getLabirinto() {
		return this.labirinto;
	}

	public Giocatore getGiocatore() {
		return this.giocatore;
	}
	
	// --- METODI AGGIUNTI PER RISOLVERE L'ERRORE ---
	
	public Stanza getStanzaCorrente() {
		return this.labirinto.getStanzaCorrente();
	}

	public void setStanzaCorrente(Stanza stanzaCorrente) {
		this.labirinto.setStanzaCorrente(stanzaCorrente);
	}
	
	// ----------------------------------------------

	/**
	 * Restituisce vero se e solo se la partita e' stata vinta
	 * @return vero se partita vinta
	 */
	public boolean vinta() {
		return this.labirinto.getStanzaCorrente() == this.labirinto.getStanzaVincente();
	}

	/**
	 * Restituisce vero se e solo se la partita e' finita
	 * @return vero se partita finita
	 */
	public boolean isFinita() {
		return finita || vinta() || (this.giocatore.getCfu() == 0);
	}

	/**
	 * Imposta la partita come finita
	 *
	 */
	public void setFinita() {
		this.finita = true;
	}
	
	public boolean giocatoreIsVivo() {
		return this.getGiocatore().getCfu() > 0;
	}
}
