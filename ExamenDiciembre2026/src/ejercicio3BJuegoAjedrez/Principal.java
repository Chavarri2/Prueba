package ejercicio3BJuegoAjedrez;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 12/12/2026
 * Ejercicio 3: 
 */
public class Principal {
	//Constante
	static final int NUMPARTIDAS=3;
	//Creamos objeto de la clase Scanner
	static Scanner teclado=new Scanner(System.in);
	public static void main(String[] args) {		
		//Declaramos variables
		Jugador jugador1;
		Jugador jugador2;
		String nombre1, nombre2;
		int elo;
		
		//Salida y entrada de datos
		System.out.println("Introduce el nombre del primer jugador");
		nombre1=teclado.nextLine();
		System.out.println("Introduce el nombre del segundo jugador");
		nombre2=teclado.nextLine();
		System.out.println("Introduce el ELO del jugador 2");
		elo=teclado.nextInt();
		teclado.nextLine();
		
		//Inicializamos jugador1 y jugador2
		jugador1=new Jugador(nombre1);
		jugador2=new Jugador(nombre2, elo);
		
		//Jugamos partidas
		jugar(jugador1, jugador2);
		
		//Mostramos estadísticas
		mostrarStadisticasGenerales(jugador1, jugador2);
		
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}
	
	//Metodo para Jugar partidas
	public static void jugar(Jugador jugador1, Jugador jugador2) {
		for (int i = 0; i < NUMPARTIDAS; i++) {
			System.out.println("Introduzca el resultado (G/P/T) de " + jugador1.getNombre());
			String resultado1=teclado.nextLine();
			System.out.println("Introduzca el resultado (G/P/T) de " + jugador2.getNombre());
			String resultado2=teclado.nextLine();
			boolean valido1= resultado1.toUpperCase().matches("[GPT]");
			boolean valido2= resultado2.toUpperCase().matches("[GPT]");
			if(valido1&&valido2) {
				jugador1.registrarResultado(resultado1);
				jugador2.registrarResultado(resultado2);
				System.out.println("Resultado guardado de manera exitosa");
			}else {
				System.out.println("Error: Los resultados introducidos no son validos intente de nuevo");
				i--;
			}
		}
	}
	
	public static void mostrarStadisticasGenerales(Jugador jugador1, Jugador jugador2) {
		System.out.println("Clasificacion:\n");
		System.out.println(jugador1);
		System.out.println("Victorias de "+jugador1.getNombre()+": "+jugador1.porcentajeVictorias()+"%");
		System.out.println(jugador2);
		System.out.println("Victorias de "+jugador2.getNombre()+": "+jugador2.porcentajeVictorias()+"%");
		System.out.println("El jugador con mejor elo es: "+Jugador.mejorElo(jugador1, jugador2).getNombre());
		System.out.println("Total de jugadores: "+Jugador.getTotalJugadores());
	}
}
