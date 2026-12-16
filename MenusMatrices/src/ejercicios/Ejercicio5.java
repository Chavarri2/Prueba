package ejercicios;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 14/12/2026
 * Tablero de Hundir la Flota (Modo Un Jugador). Crea una versión simplificada del juego sobre
 * un tablero de 6×6. Al iniciar, el programa colocará ocultos 4 barcos de 1 casilla en posiciones
 * aleatorias sin solaparse. El jugador dispondrá de 12 intentos y un menú en cada turno:
 * 1. Ver tablero visible (mostrando '~' en casillas sin explorar, 'X' en agua y 'T' en barco tocado).
 * 2. Realizar disparo (introduciendo fila y columna).
 * 3. Usar sonar (revela cuántas casillas con barco hay alrededor de una coordenada dada, máximo 1 uso
 * por partida).
 * 4. Rendirse y mostrar la ubicación de todos los barcos.
 */
public class Ejercicio5 {
	//Creamos objeto de la clase Scanner
	static Scanner teclado=new Scanner(System.in);
	public static void main(String[] args) {
		//Declaramos variables
		char[][] tablero=new char[6][6];
		
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}
	
	//Metodo para jugar partida
	public static void jugarPartida(char[][] tablero) {
		
	}
	
	//Metodo para realizar disparo
	public static boolean disparo(char[][] tablero, int[] posicion) {
		if(tablero[posicion[0]][posicion[1]]=='~') {
			
			return true;
		}
		return false;
	}
	
	//Metodo para mostrar menu y elegir opcion
	public static int elegirOpcion() {
		int opcion;
		System.out.println("Introduce una opcion\n"
				+ "1. Ver tablero\n"
				+ "2. Realizar disparo\n"
				+ "3. Usar sonar\n"
				+ "4 rendirse y mostrar la ubicacion de todos los barcos");
		opcion=teclado.nextInt();
		return opcion;
	}
	
	//Metodo para elegir las posiciones de los barcos
	public static int[] posicionBarcos(char[][] tablero) {
		int[] posicion= new int[2];
		posicion[0]=(int)(Math.random()*tablero.length);
		posicion[1]=(int)(Math.random()*tablero[0].length);
		return posicion;
	}
	
	//Metodo para visualizar el tablero
	public static void mostrarTablero(char[][] tablero) {
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				System.out.print(tablero[i][j]+"\t");
			}
			System.out.println();
		}
	}
}
