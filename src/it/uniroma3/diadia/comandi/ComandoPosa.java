package it.uniroma3.diadia.comandi;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.IO;
public class ComandoPosa implements Comando {
    private String nomeAttrezzo;

    @Override
    public void esegui(Partita partita,IO io) {
        if (nomeAttrezzo == null) {
            System.out.println("Cosa vuoi posare? Specifica un attrezzo.");
            return;
        }

        if (partita.getGiocatore().getBorsa().hasAttrezzo(nomeAttrezzo)) {
            Attrezzo a = partita.getGiocatore().getBorsa().removeAttrezzo(nomeAttrezzo);
            partita.getLabirinto().getStanzaCorrente().addAttrezzo(a);
            System.out.println("Hai posato: " + nomeAttrezzo);
        } else {
            System.out.println("Attrezzo non presente nella borsa.");
        }
    }

    @Override
    public void setParametro(String parametro) {
        this.nomeAttrezzo = parametro;
    }

    @Override
    public String getNome() { return "posa"; }

    @Override
    public String getParametro() { return this.nomeAttrezzo; }
}
