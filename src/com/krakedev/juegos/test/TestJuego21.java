package com.krakedev.juegos.test;

import java.util.ArrayList;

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
		
		ArrayList<Jugador> ganadores = new ArrayList<>();
		
		for(int i=0;i<10;i++) {
			System.out.println("----PARTIDA----");
			juego21.inicializar();
			
			ganadores=juego21.jugar();
			
			for(Jugador jugador:juego21.getJugadores()) {
				jugador.imprimir();
			}
			
			if(ganadores.size()>0) {
				System.out.println("---GANADORES---");
				for(Jugador jugador:ganadores) {
					System.out.println(jugador.getNickname());
				}
			}else {
				System.out.println("No hay ganadores");
			}
		}
		
		
		
		//juego21.repartirRonda();
		
	//	for(Jugador jugador:juego21.getJugadores()) {
	//		jugador.imprimir();
	//	}
		
		
	//	juego21.getDealer().imprimirNaipe();
		
		
		
		
	}

}
