package it.uniroma3.diadia.ambienti;

public class StanzaBloccata extends Stanza {
    // Il campo ora è fortemente tipizzato con l'enum Direzione
    private Direzione direzioneBloccata;
    private String attrezzoSbloccante;

    public StanzaBloccata(String nome, Direzione direzioneBloccata, String attrezzoSbloccante) {
        super(nome);
        this.direzioneBloccata = direzioneBloccata;
        this.attrezzoSbloccante = attrezzoSbloccante;
    }

    @Override
    public Stanza getStanzaAdiacente(Direzione direzione) {
        // Con gli enum possiamo usare tranquillamente l'operatore == per il confronto!
        if (direzione == this.direzioneBloccata && !this.hasAttrezzo(this.attrezzoSbloccante)) {
            return this; // Resta nella stessa stanza perché è bloccata
        }
        return super.getStanzaAdiacente(direzione);
    }

    @Override
    public String getDescrizione() {
        return super.getDescrizione() + "\nAttenzione: la direzione " + direzioneBloccata.toString().toLowerCase() + 
               " è bloccata. Ti serve l'oggetto: " + attrezzoSbloccante;
    }
}