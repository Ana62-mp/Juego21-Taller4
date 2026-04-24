package com.krakedev.juegos.entidades;

import java.util.ArrayList;

public class Jugador {
	private String nickname;
	private ArrayList<Carta> cartas = new ArrayList<>();
	private int puntajeCartas;
	
	public Jugador(String nickname) {
		super();
		this.nickname = nickname;
		this.cartas = cartas;
	}
	public int getPuntajeCartas() {
		return puntajeCartas;
	}
	public void setPuntajeCartas(int puntajeCartas) {
		this.puntajeCartas = puntajeCartas;
	}
	public ArrayList<Carta> getCartas() {
		return cartas;
	}
	public void setCartas(ArrayList<Carta> cartas) {
		this.cartas = cartas;
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	//METODOS
	public void recibirCarta(Carta carta) {
		cartas.add(carta);
	}
	
	public void imprimir() {
		System.out.println("---Nickname: " + nickname+"---");
		System.out.println("--Cartas de " + nickname+"--");
		for(Carta carta:cartas) {
			carta.imprimir();
		}
		
	}
	
	
}
