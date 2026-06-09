package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.IO;

public class ComandoVai implements Comando {
    private String parametro;

    @Override
    public void esegui(Partita partita, IO io) {
    	Stanza stanzaCorrente = partita.getLabirinto().getStanzaCorrente();
        Stanza prossimaStanza = null;
        
        if (this.parametro == null) {
            io.mostraMessaggio("Dove vuoi andare? Devi specificare una direzione");
            return;
        }
        
        Direzione direzione = null;
        try {
            // Convertiamo la stringa in maiuscolo per farla corrispondere all'enum (es. "nord" -> Direzione.NORD)
            direzione = Direzione.valueOf(this.parametro.toUpperCase());
        } catch (IllegalArgumentException e) {
            io.mostraMessaggio("Direzione inesistente");
            return;
        }
        
        prossimaStanza = stanzaCorrente.getStanzaAdiacente(direzione);
        if (prossimaStanza == null) {
            io.mostraMessaggio("Direzione inesistente");
            return;
        }
        
        partita.getLabirinto().setStanzaCorrente(prossimaStanza);
        io.mostraMessaggio(partita.getLabirinto().getStanzaCorrente().getNome());
        partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
    }

    @Override
    public void setParametro(String parametro) { 
        this.parametro = parametro; 
    }

    @Override
    public String getNome() { 
        return "vai"; 
    }

    @Override
    public String getParametro() { 
        return this.parametro; 
    }
}