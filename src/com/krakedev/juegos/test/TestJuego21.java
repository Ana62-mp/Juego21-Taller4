package com.krakedev.juegos.test;

import com.krakedev.juegos.entidades.Carta;
import com.krakedev.juegos.entidades.Jugador;
import com.krakedev.juegos.servicios.Juego21;

public class TestJuego21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Juego21 juego21 = new Juego21();
		juego21.agregarJugador(new Jugador("Anas"));
		juego21.agregarJugador(new Jugador("Dayas"));
		juego21.agregarJugador(new Jugador("Juanse"));
		
		juego21.inicializar();
		
		juego21.repartirRonda();
		
		for(Jugador jugador:juego21.getJugadores()) {
			jugador.imprimir();
		}
		
		
		juego21.getDealer().imprimirNaipe();
	}

}
