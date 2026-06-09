package it.uniroma3.diadia.comandi;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.IO;
public class ComandoPrendi implements Comando {
    private String nomeAttrezzo;

    @Override
    public void esegui(Partita partita,IO io) {
        if (nomeAttrezzo == null) {
            System.out.println("Cosa vuoi prendere? Specifica un attrezzo.");
            return;
        }

        if (partita.getLabirinto().getStanzaCorrente().hasAttrezzo(nomeAttrezzo)) {
            Attrezzo a = partita.getLabirinto().getStanzaCorrente().getAttrezzo(nomeAttrezzo);
            partita.getGiocatore().getBorsa().addAttrezzo(a);
            partita.getLabirinto().getStanzaCorrente().removeAttrezzo(a);
            System.out.println("Hai preso: " + nomeAttrezzo);
        } else {
            System.out.println("Attrezzo non presente nella stanza.");
        }
    }

    @Override
    public void setParametro(String parametro) {
        this.nomeAttrezzo = parametro;
    }

    @Override
    public String getNome() { return "prendi"; }

    @Override
    public String getParametro() { return this.nomeAttrezzo; }
}
