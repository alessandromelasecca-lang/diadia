package it.uniroma3.diadia;

import java.util.Scanner;

public class IOConsole implements IO {
	private Scanner scannerDiLinee;

	// Costruttore di default (mantenuto per compatibilità con i test esistenti)
	public IOConsole() {
		this.scannerDiLinee = new Scanner(System.in);
	}

	// ESERCIZIO 20: Nuovo costruttore per iniettare lo Scanner gestito dal main
	public IOConsole(Scanner scanner) {
		this.scannerDiLinee = scanner;
	}

	@Override
	public void mostraMessaggio(String msg) {
		System.out.println(msg);
	}

	@Override
	public String leggiRiga() {
		return scannerDiLinee.nextLine();
	}
}