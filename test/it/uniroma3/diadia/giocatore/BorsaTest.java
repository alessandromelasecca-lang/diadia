package it.uniroma3.diadia.giocatore;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class BorsaTest {

	private Borsa borsaVuota;
	private Borsa borsaPiena;
	private Borsa borsaOrdinamento;
	
	private Attrezzo piuma;
	private Attrezzo incudine;
	private Attrezzo piombo;
	private Attrezzo libro;
	private Attrezzo ps;

	@BeforeEach
	public void setUp() {
		// Setup test originali
		this.borsaVuota = new Borsa();
		this.borsaPiena = new Borsa(5); 
		this.piuma = new Attrezzo("piuma", 1);
		this.incudine = new Attrezzo("incudine", 10);
		
		// Setup nuovi test (Esercizio 5)
		this.borsaOrdinamento = new Borsa(30);
		this.piombo = new Attrezzo("piombo", 10);
		this.libro = new Attrezzo("libro", 5);
		this.ps = new Attrezzo("ps", 5);
		
		this.borsaOrdinamento.addAttrezzo(piombo);
		this.borsaOrdinamento.addAttrezzo(piuma);
		this.borsaOrdinamento.addAttrezzo(libro);
		this.borsaOrdinamento.addAttrezzo(ps);
	}

	// --- TEST ORIGINALI ---

	@Test
	public void testAddAttrezzoPesoConsentito() {
		assertTrue(this.borsaVuota.addAttrezzo(this.piuma));
		assertEquals(1, this.borsaVuota.getPeso());
	}

	@Test
	public void testAddAttrezzoTroppoPesante() {
		assertFalse(this.borsaPiena.addAttrezzo(this.incudine));
	}

	@Test
	public void testRemoveAttrezzo() {
		this.borsaVuota.addAttrezzo(this.piuma);
		assertEquals(this.piuma, this.borsaVuota.removeAttrezzo("piuma"));
		assertTrue(this.borsaVuota.isEmpty());
	}

	// --- NUOVI TEST (ESERCIZIO 5) ---

	@Test
	public void testGetContenutoOrdinatoPerPeso() {
		List<Attrezzo> lista = this.borsaOrdinamento.getContenutoOrdinatoPerPeso();
		assertEquals("piuma", lista.get(0).getNome());
		assertEquals("libro", lista.get(1).getNome()); // a parità di peso (5), 'l' viene prima di 'p'
		assertEquals("ps", lista.get(2).getNome());
		assertEquals("piombo", lista.get(3).getNome());
	}

	@Test
	public void testGetContenutoOrdinatoPerNome() {
		SortedSet<Attrezzo> set = this.borsaOrdinamento.getContenutoOrdinatoPerNome();
		Attrezzo[] array = set.toArray(new Attrezzo[0]);
		assertEquals("libro", array[0].getNome());
		assertEquals("piombo", array[1].getNome());
		assertEquals("piuma", array[2].getNome());
		assertEquals("ps", array[3].getNome());
	}

	@Test
	public void testGetContenutoRaggruppatoPerPeso() {
		Map<Integer, Set<Attrezzo>> mappa = this.borsaOrdinamento.getContenutoRaggruppatoPerPeso();
		assertTrue(mappa.containsKey(1));
		assertTrue(mappa.containsKey(5));
		assertTrue(mappa.containsKey(10));
		
		assertEquals(1, mappa.get(1).size());
		assertEquals(2, mappa.get(5).size());
		assertEquals(1, mappa.get(10).size());
	}

	@Test
	public void testGetSortedSetOrdinatoPerPeso() {
		SortedSet<Attrezzo> set = this.borsaOrdinamento.getSortedSetOrdinatoPerPeso();
		Attrezzo[] array = set.toArray(new Attrezzo[0]);
		assertEquals("piuma", array[0].getNome());
		assertEquals("libro", array[1].getNome());
		assertEquals("ps", array[2].getNome());
		assertEquals("piombo", array[3].getNome());
	}
}