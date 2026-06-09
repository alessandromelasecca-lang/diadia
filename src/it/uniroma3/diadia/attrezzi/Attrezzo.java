package it.uniroma3.diadia.attrezzi;

import java.util.Objects;

public class Attrezzo implements Comparable<Attrezzo> {

	private String nome;
	private int peso;

	public Attrezzo(String nome, int peso) {
		this.peso = peso;
		this.nome = nome;
	}

	public String getNome() { return this.nome; }

	public int getPeso() { return this.peso; }

	@Override
	public String toString() {
		return this.getNome() + " (" + this.getPeso() + "kg)";
	}

	@Override
	public int hashCode() {
		return Objects.hash(nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Attrezzo that = (Attrezzo) obj;
		return Objects.equals(nome, that.nome);
	}

	@Override
	public int compareTo(Attrezzo that) {
		return this.getNome().compareTo(that.getNome());
	}
}