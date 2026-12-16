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
			System.out.printf("--- Partida %d ---\n",(i+1));
			System.out.println("Introduzca el resultado (G/P/T) de " + jugador1.getNombre());
			String resultado=teclado.nextLine().toUpperCase();
			i+=Registrar(resultado, jugador1, jugador2);
		}
	}

	private static int Registrar(String resultado, Jugador jugador1, Jugador jugador2) {
		if(resultado.equals("G")) {
			jugador1.registrarResultado("G");
			jugador2.registrarResultado("P");
			System.out.println("Resultado guardado de manera exitosa");
		}else if(resultado.equals("P")) {
			jugador1.registrarResultado("P");
			jugador2.registrarResultado("G");
			System.out.println("Resultado guardado de manera exitosa");
		}else if(resultado.equals("T")){
			jugador1.registrarResultado("T");
			jugador2.registrarResultado("T");
			System.out.println("Resultado guardado de manera exitosa");
		}else {
			System.out.println("Error: Los resultados introducidos no son validos intente de nuevo");
			return -1;
		}
		return 0;
	}

	public static void mostrarStadisticasGenerales(Jugador jugador1, Jugador jugador2) {
		System.out.println("\nClasificacion:\n");
		System.out.println(jugador1);
		System.out.printf("Victorias de %s: %.2f%%\n\n", jugador1.getNombre(), jugador1.porcentajeVictorias());
		System.out.println(jugador2);
		System.out.printf("Victorias de %s: %.2f%%\n\n", jugador2.getNombre(), jugador2.porcentajeVictorias());
		System.out.println("El jugador con mejor elo es: "+Jugador.mejorElo(jugador1, jugador2).getNombre());
		System.out.println("Total de jugadores: "+Jugador.getTotalJugadores());
	}
}
