package it.uniroma3.diadia;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * IOSimulator - Simulatore di I/O basato sul Java Collection Framework.
 * Raccoglie la cronologia dei messaggi associandoli alla riga di comando corrente.
 */
public class IOSimulator implements IO {

	private List<String> righeDaLeggere;
	private int indiceRigheLette;
	private List<String> messaggiProdotti;
	
	// Esercizio 7: Mappa per ricordare i messaggi prodotti in corrispondenza di ciascuna riga
	private Map<Integer, List<String>> messaggiPerRigaLetta;

	public IOSimulator(List<String> righeDaLeggere) {
		this.righeDaLeggere = righeDaLeggere;
		this.indiceRigheLette = 0;
		this.messaggiProdotti = new ArrayList<>();
		this.messaggiPerRigaLetta = new HashMap<>();
	}

	@Override
	public String leggiRiga() {
		if (this.indiceRigheLette < this.righeDaLeggere.size()) {
			String riga = this.righeDaLeggere.get(this.indiceRigheLette);
			this.indiceRigheLette++;
			return riga;
		}
		return null; // Nessun comando rimasto
	}

	@Override
	public void mostraMessaggio(String messaggio) {
		this.messaggiProdotti.add(messaggio);
		
		// Associa il messaggio stampato all'indice della riga attualmente in esecuzione.
		// I messaggi mostrati prima di leggere il primo comando (es. il benvenuto) avranno chiave 0.
		// I messaggi in risposta al primo comando avranno chiave 1, e così via.
		int rigaCorrenteIndex = this.indiceRigheLette;
		this.messaggiPerRigaLetta.putIfAbsent(rigaCorrenteIndex, new ArrayList<>());
		this.messaggiPerRigaLetta.get(rigaCorrenteIndex).add(messaggio);
	}

	public List<String> getMessaggiProdotti() {
		return this.messaggiProdotti;
	}

	/**
	 * Esercizio 7: Consente di recuperare solo i messaggi generati da una specifica riga di comando.
	 * @param indiceRiga l'indice della riga (0 per l'inizializzazione, 1 per il primo comando, ecc.)
	 * @return la lista di messaggi prodotti in quel preciso step
	 */
	public List<String> getMessaggiDellaRigaLetta(int indiceRiga) {
		return this.messaggiPerRigaLetta.getOrDefault(indiceRiga, new ArrayList<>());
	}
}