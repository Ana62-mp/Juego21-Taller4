package com.krakedev.juegos.servicios;

import java.util.ArrayList;

import com.krakedev.juegos.entidades.Carta;
import com.krakedev.juegos.entidades.Jugador;

public class Juego21 {
	private ArrayList<Jugador> jugadores = new ArrayList<>();
	private Dealer dealer;
	
	public ArrayList<Jugador> getJugadores() {
		return jugadores;
	}
	public void setJugadores(ArrayList<Jugador> jugadores) {
		this.jugadores = jugadores;
	}
	public Dealer getDealer() {
		return dealer;
	}
	public void setDealer(Dealer dealer) {
		this.dealer = dealer;
	}
	
	
	public void cargarValores() {
		
		for(Carta carta: dealer.getNaipe()) {
			if(carta.getValor()=="A") {
				carta.setValorJuego(11);
			}else if(carta.getValor()=="J" || carta.getValor()=="K" || carta.getValor()=="Q") {
				carta.setValorJuego(10);
			}else {
				carta.setValorJuego(Integer.parseInt(carta.getValor()));
				
			}
		}
		
	}
	
	

	//METODOS
	public void inicializar() {
		this.dealer = new Dealer();
		cargarValores();
	}
	
	public void agregarJugador(Jugador jugador) {
		jugadores.add(jugador);
	}
	
	private void repartirCarta(Jugador jugador) {
		Carta cartaEnt = dealer.entregarCarta();
		jugador.recibirCarta(cartaEnt);
	}
	
	public void repartirRonda() {
		for(Jugador jugador:jugadores) {
			repartirCarta(jugador);
		}
		calcularTotal();
	}
	
	public void calcularTotal() {
		for(Jugador jugador:jugadores) {
			int sumaCartas = 0;
			for(Carta carta:jugador.getCartas()) {
				sumaCartas += carta.getValorJuego();
			}
			jugador.setPuntajeCartas(sumaCartas);
		}
	}
	
	public ArrayList<Jugador> validarGanadores(){
		ArrayList<Jugador> ganadores = new ArrayList<>();
		for(Jugador jugador:jugadores) {
			if(jugador.getPuntajeCartas() == 21) {
				ganadores.add(jugador);
			}
		}
		return ganadores;
	}
	
	public ArrayList<Jugador> jugar() {
		ArrayList<Jugador> ganadores = new ArrayList<>();
		encerarJugadores();
		for(int i=0;i<3;i++) {
			repartirRonda();
			ganadores = validarGanadores();
			if(ganadores.size()>0) {
				break;
			}
		}
		return ganadores;
	}
	
	public void encerarJugadores() {
		for(Jugador jugador:jugadores) {
			jugador.setCartas(new ArrayList<Carta>());
			jugador.setPuntajeCartas(0);
		}
	}
	
}
