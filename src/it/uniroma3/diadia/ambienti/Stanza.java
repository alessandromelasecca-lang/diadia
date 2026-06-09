package it.uniroma3.diadia.ambienti;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class Stanza {
	
	private String nome;
    private Map<String, Attrezzo> attrezzi;
    // PASSO 1: Cambiata la chiave della mappa da String a Direzione
    private Map<Direzione, Stanza> stanzeAdiacenti;
    private AbstractPersonaggio personaggio;
    
    public Stanza(String nome) {
        this.nome = nome;
        this.attrezzi = new HashMap<>();
        this.stanzeAdiacenti = new HashMap<>();
    }

    // PASSO 2: Aggiornato il metodo per accettare l'enum Direzione
    public void impostaStanzaAdiacente(Direzione direzione, Stanza stanza) {
        this.stanzeAdiacenti.put(direzione, stanza);
    }
    
    // PASSO 3: Aggiornato il tipo di ritorno della mappa
    public Map<Direzione, Stanza> getMapStanzeAdiacenti() {
    	return this.stanzeAdiacenti; 
    }

    // PASSO 4: Aggiornato il metodo di ricerca adiacenza con l'enum
	public Stanza getStanzaAdiacente(Direzione direzione) {
        return this.stanzeAdiacenti.get(direzione);
	}

    public String getNome() {
        return this.nome;
    }
    
    public void setPersonaggio(AbstractPersonaggio personaggio) {
        this.personaggio = personaggio;
    }

    public AbstractPersonaggio getPersonaggio() {
        return this.personaggio;
    }

    public String getDescrizione() {
        return this.toString();
    }

    public Collection<Attrezzo> getAttrezzi() {
        return this.attrezzi.values();
    }

    public boolean addAttrezzo(Attrezzo attrezzo) {
        if (attrezzo != null) {
            this.attrezzi.put(attrezzo.getNome(), attrezzo);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
    	StringBuilder risultato = new StringBuilder();
    	risultato.append(this.nome);
    	risultato.append("\nUscite: ");
    	// PASSO 5: Ciclo aggiornato per scorrere le chiavi di tipo Direzione
    	for (Direzione direzione : this.stanzeAdiacenti.keySet()) {
    		risultato.append(" ").append(direzione.toString().toLowerCase());
    	}
    	risultato.append("\nAttrezzi nella stanza: ");
    	for (Attrezzo attrezzo : this.attrezzi.values()) {
    		risultato.append(attrezzo.getNome()).append(" ");
    	}
    	if (this.personaggio != null) {
            risultato.append("\nPersonaggio nella stanza: ").append(this.personaggio.getNome());
        }
    	return risultato.toString();
    }

    public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.containsKey(nomeAttrezzo);
	}

	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);	
	}

	public boolean removeAttrezzo(Attrezzo attrezzo) {
		if (attrezzo != null) {
			return this.attrezzi.remove(attrezzo.getNome()) != null;
		}
		return false;
	}

    // PASSO 6: Cambiato il tipo di ritorno del Set in Direzione
	public Set<Direzione> getDirezioni() {
		return this.stanzeAdiacenti.keySet();
    }
}