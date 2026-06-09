package it.uniroma3.diadia.giocatore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import java.util.HashMap;
import java.util.Map;
import it.uniroma3.diadia.Configurazione; 

public class Borsa {
	
	
	private Map<String, Attrezzo> attrezzi;
	private int pesoMax;
	private int pesoAttuale; 
	
	public Borsa() {
		
		this(Configurazione.getPesoMax());
	}
	
	public Borsa(int pesoMax) {
		this.pesoMax = pesoMax;
		this.attrezzi = new HashMap<>(); 
		this.pesoAttuale = 0;
	}
	
	
	/**
	 * Aggiunge un attrezzo alla borsa se il peso lo consente.
	 * Il limite sul numero massimo di attrezzi è stato rimosso (Homework C).
	 * @param attrezzo l'attrezzo da aggiungere
	 * @return true se aggiunto, false se non c'è spazio sufficiente (in peso)
	 */
	public boolean addAttrezzo(Attrezzo attrezzo) {
		if (attrezzo == null) return false;
		
		
		if (this.getPeso() + attrezzo.getPeso() > this.getPesoMax()) {
			return false;
		}
		
		this.attrezzi.put(attrezzo.getNome(), attrezzo);
		this.pesoAttuale += attrezzo.getPeso(); // Aggiorno il peso corrente
		return true;
	}
	
	public int getPesoMax() {
		return this.pesoMax;
	}
	
	/**
	 * Restituisce l'attrezzo richiesto sfruttando l'efficienza della mappa.
	 * (Nessun ciclo for necessario)
	 */
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);
	}
	
	/**
	 * Restituisce il peso attuale aggiornato in tempo reale.
	 */
	public int getPeso() {
		return this.pesoAttuale;
	}
	
	public boolean isEmpty() {
		return this.attrezzi.isEmpty();
	}
	
	/**
	 * Rimosso il vecchio limite dei 10 slot. 
	 * Volendo, una borsa non è mai "piena" di spazi, ma potrebbe esserlo di peso.
	 * In base alle specifiche vecchie, questo metodo verificava gli slot. L'ho omesso
	 * o lo possiamo sostituire con un controllo sul peso (es. non c'è più capienza per niente).
	 */
	
	public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.containsKey(nomeAttrezzo);
	}
	
	/**
	 * Rimuove un attrezzo sfruttando direttamente la mappa.
	 * (Nessun ciclo for necessario)
	 */
	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
		Attrezzo rimosso = this.attrezzi.remove(nomeAttrezzo);
		if (rimosso != null) {
			this.pesoAttuale -= rimosso.getPeso(); // Sottraggo il peso dell'oggetto rimosso
		}
		return rimosso;
	}
	
	@Override
	public String toString() {
		StringBuilder s = new StringBuilder();
		if (!this.isEmpty()) {
			s.append("Contenuto borsa (").append(this.getPeso()).append("kg/").append(this.getPesoMax()).append("kg): ");
			for (Attrezzo a : this.attrezzi.values()) {
				s.append(a.toString()).append(" ");
			}
		} else {
			s.append("Borsa vuota");
		}
		return s.toString();
	}
	/**
	 * Restituisce la lista degli attrezzi nella borsa ordinati per peso e poi per nome
	 */
	public List<Attrezzo> getContenutoOrdinatoPerPeso() {
		List<Attrezzo> risultato = new ArrayList<>(this.attrezzi.values());
		
		Collections.sort(risultato, new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				int cmp = a1.getPeso() - a2.getPeso();
				if (cmp == 0) {
					cmp = a1.getNome().compareTo(a2.getNome());
				}
				return cmp;
			}
		});
		
		return risultato;
	}

	/**
	 * Restituisce l'insieme degli attrezzi ordinati per nome
	 */
	public SortedSet<Attrezzo> getContenutoOrdinatoPerNome() {
		return new TreeSet<>(this.attrezzi.values());
	}

	/**
	 * Restituisce una mappa che associa un peso all'insieme degli attrezzi con quel peso
	 */
	public Map<Integer, Set<Attrezzo>> getContenutoRaggruppatoPerPeso() {
		Map<Integer, Set<Attrezzo>> risultato = new HashMap<>();
		
		for (Attrezzo a : this.attrezzi.values()) {
			Integer peso = a.getPeso();
			if (!risultato.containsKey(peso)) {
				risultato.put(peso, new HashSet<Attrezzo>());
			}
			risultato.get(peso).add(a);
		}
		
		return risultato;
	}

	/**
	 * Restituisce un SortedSet ordinato per peso e poi per nome
	 */
	public SortedSet<Attrezzo> getSortedSetOrdinatoPerPeso() {
		SortedSet<Attrezzo> risultato = new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				int cmp = a1.getPeso() - a2.getPeso();
				if (cmp == 0) {
					cmp = a1.getNome().compareTo(a2.getNome());
				}
				return cmp;
			}
		});
		
		risultato.addAll(this.attrezzi.values());
		return risultato;
	}
}