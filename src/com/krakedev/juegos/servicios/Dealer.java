package com.krakedev.juegos.servicios;

import java.util.ArrayList;

import com.krakedev.juegos.entidades.Carta;

public class Dealer {
	private ArrayList<Carta> naipe;

	
	
	public Dealer() {
		super();
		this.naipe = new ArrayList<>();
		generarNaipe();
	}

	public ArrayList<Carta> getNaipe() {
		return naipe;
	}

	public void setNaipe(ArrayList<Carta> naipe) {
		this.naipe = naipe;
	}
	
	public void generarNaipe() {
		String[] valores = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
		ArrayList<String> palos = new ArrayList<>();
		palos.add("T");
		palos.add("CN");
		palos.add("CR");
		palos.add("D");
		
		for(String palo:palos) {
			naipe.add(new Carta("A",palo));
			naipe.add(new Carta("J",palo));
			naipe.add(new Carta("Q",palo));
			naipe.add(new Carta("K",palo));
			
			for(int i=2;i<=10;i++) {
				naipe.add(new Carta(i+"",palo));
			}
		}
	}
	
	public void imprimirNaipe() {
		System.out.println("----NAIPE----");
		for(Carta carta:naipe) {
			carta.imprimir();
		}
	}
	
	public int generarAleatorio(int maximo) {
		int numero = (int)(Math.random() * (maximo + 1));
		return numero;
		
	}
	
	public Carta entregarCarta() {
		int numCarta=generarAleatorio(naipe.size()-1);
		Carta carta = naipe.get(numCarta);
		naipe.remove(numCarta);
		return carta;
	}
	
	
	
	
	 
}
	
	
	
	

