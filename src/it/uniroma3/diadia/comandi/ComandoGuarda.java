package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;

public class ComandoGuarda extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        System.out.println(partita.getLabirinto().getStanzaCorrente().getDescrizione());
        System.out.println("CFU rimanenti: " + partita.getGiocatore().getCfu());
        System.out.println(partita.getGiocatore().getBorsa().toString());
    }

    @Override
    public String getNome() { 
        return "guarda"; 
    }
}