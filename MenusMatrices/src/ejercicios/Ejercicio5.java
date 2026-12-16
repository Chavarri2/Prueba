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
		//Llamamos al metodo rellenar tablero
		rellenarTablero(tablero);
		//Salida de datos
		System.out.println("Fin de la partida");
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}

	//Metodo para jugar partida
	public static void jugarPartida(char[][] tablero) {
		//Constante
		final int INTENTOSMAX=12;
		//Declaramos variables
		int [] posicionBarco1=new int[2],posicionBarco2=new int[2],posicionBarco3=new int[2],posicionBarco4=new int[2];
		int opcion, intentos=0;
		boolean usarSonar=true;
		//Inicializamos
		posicionBarco1=posicionBarcos(tablero);
		posicionBarco2=posicionBarcos(tablero);
		posicionBarco3=posicionBarcos(tablero);
		posicionBarco4=posicionBarcos(tablero);

		do {
			opcion=elegirOpcion();

			switch (opcion) {
			case 1:
				mostrarTableroVisible(tablero);
				break;
			case 2:
				System.out.println("Introduce una fila");
				int filaDisparo=teclado.nextInt();
				System.out.println("Introduce una columna");
				int columnaDisparo=teclado.nextInt();
				if (disparo(tablero, new int[] {filaDisparo, columnaDisparo})) {
					asignarDisparo(tablero, new int[]{filaDisparo, columnaDisparo}, posicionBarco1, posicionBarco2, posicionBarco3, posicionBarco4);
				}else {
					intentos--;
				}
				break;
			case 3:
				if(usarSonar){
					
				}else {
					intentos--;
				}
				break;
			case 4:
				System.out.println("Ha decidido rendirse");
				mostrarTableroBarcos(tablero, posicionBarco1, posicionBarco2, posicionBarco3, posicionBarco4);
				break;
			default:
				System.out.println("Error: opcion invalida");
				break;
			}
			intentos++;
		}while(opcion!=4 && intentos!=INTENTOSMAX);

	}

	//Metodo sonar que detecta si hay algun barco alrededor
	public static int sonar(char[][] tablero, int[] posicion, int[] barco1, int[] barco2, int[] barco3, int[] barco4) {
		int recorridoMaximo=3;
		int contador=0, recorrerFila=posicion[0], recorrerColumna=posicion[1];
		if(posicion[0]==0 && posicion[1]=0) {
			
		}else if() {
			
		}else if() {
			
		}else if() {
			
		}else {
			
		}
		
		for (int i = recorrerFila; i < recorrerFila+recorridoMaximo; i++) {
			for (int j = recorrerFila; j < recorrerColumna+recorridoMaximo; j++) {
				tablero[0][1]=' ';
			}
		}
		return contador;
	}

	//Metodo para asignar un disparo a una posicion
	public static void asignarDisparo(char[][] tablero, int[] posicionElegida, int[] barco1,int[] barco2, int[] barco3, int[] barco4) {
		if(posicionElegida[0]==barco1[0] && posicionElegida[1]==barco1[1]) {
			tablero[posicionElegida[0]][posicionElegida[1]]='T';

		}else if(posicionElegida[0]==barco2[0] && posicionElegida[1]==barco2[1]) {
			tablero[posicionElegida[0]][posicionElegida[1]]='T';

		}else if(posicionElegida[0]==barco3[0] && posicionElegida[1]==barco3[1]) {
			tablero[posicionElegida[0]][posicionElegida[1]]='T';

		}else if(posicionElegida[0]==barco4[0] && posicionElegida[1]==barco4[1]) {
			tablero[posicionElegida[0]][posicionElegida[1]]='T';

		}else {
			tablero[posicionElegida[0]][posicionElegida[1]]='X';
		}
	}

	//Metodo para realizar disparo
	public static boolean disparo(char[][] tablero, int[] posicion) {
		if(posicion[0]<0 || posicion[0]>tablero.length || posicion[1]<0 || posicion[1]>tablero[0].length) {
			return false;
		}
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
	public static void mostrarTableroBarcos(char[][] tablero, int[] barco1, int[] barco2, int[] barco3, int[]barco4) {
		rellenarTablero(tablero);
		tablero[barco1[0]][barco1[1]]='T';
		tablero[barco2[0]][barco2[1]]='T';
		tablero[barco3[0]][barco3[1]]='T';
		tablero[barco4[0]][barco4[1]]='T';
		mostrarTableroVisible(tablero);
	}

	//Metodo para visualizar el tablero
	public static void mostrarTableroVisible(char[][] tablero) {
		System.out.println("Tablero Visible");
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				System.out.print(tablero[i][j]+"\t");
			}
			System.out.println();
		}
	}

	//Metodo para rellenar el tablero
	public static void rellenarTablero(char[][] tablero) {
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				tablero[i][j]='~';
			}
		}
	}
}
