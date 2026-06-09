package it.uniroma3.diadia.comandi;

import java.util.Scanner;

public class FabbricaDiComandiIntrospettiva implements FabbricaDiComandi {

	@Override
	public Comando costruisciComando(String istruzione) {
		Scanner scannerDiParole = new Scanner(istruzione);
		String nomeComando = null;
		String parametro = null;
		Comando comando = null;

		if (scannerDiParole.hasNext()) {
			nomeComando = scannerDiParole.next(); // Prima parola (es. "vai")
		}
		if (scannerDiParole.hasNext()) {
			parametro = scannerDiParole.next();   // Seconda parola (es. "nord")
		}
		scannerDiParole.close();

		if (nomeComando == null) {
			return new ComandoNonValido();
		}

		try {
			// Sfruttiamo la convenzione sui nomi: 
			// se l'utente scrive "vai", cerchiamo la classe "it.uniroma3.diadia.comandi.ComandoVai"
			String nomeClasse = "it.uniroma3.diadia.comandi.Comando" + 
					Character.toUpperCase(nomeComando.charAt(0)) + 
					nomeComando.substring(1);
			
			// Carichiamo la classe in memoria a tempo di esecuzione tramite Reflection
			Class<?> classeComando = Class.forName(nomeClasse);
			
			// Istanziamo un nuovo oggetto invocando il costruttore di default senza parametri
			comando = (Comando) classeComando.getDeclaredConstructor().newInstance();
			comando.setParametro(parametro);
			
		} catch (Exception e) {
			// Se la classe non esiste (es. l'utente scrive "vola") o se si verificano errori di introspezione,
			// intercettiamo le eccezioni e restituiamo un ComandoNonValido
			comando = new ComandoNonValido();
		}

		return comando;
	}
}