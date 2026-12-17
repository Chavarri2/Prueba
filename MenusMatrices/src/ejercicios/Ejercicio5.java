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
		//LLamamos al metodo jugar partida
		jugarPartida(tablero);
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
			System.out.println("Tienes "+(INTENTOSMAX-intentos)+" numero/s de intentos");
			switch (opcion) {
			case 1:
				mostrarTableroVisible(tablero);
				intentos--;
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
				int[] posicion=new int[2];
				System.out.println("Introduce la posicion en la fila ");
				posicion[0]=teclado.nextInt();
				System.out.println("Introduce la posicion en la columna ");
				posicion[1]=teclado.nextInt();
				if(usarSonar&& posicion[0]>=0 && posicion[0]<tablero.length &&
						posicion[1]>=0 && posicion[1]<tablero.length){
					System.out.println("Hay "+sonar(posicion, posicionBarco1, posicionBarco2, posicionBarco3, posicionBarco4)+" barcos cerca");
					usarSonar=false;
				}else {
					System.out.println("El sonar ya habia sido usado previamente");
					intentos--;
				}
				break;
			case 4:
				System.out.println("Ha decidido rendirse");
				mostrarTableroBarcos(tablero, posicionBarco1, posicionBarco2, posicionBarco3, posicionBarco4);
				break;
			default:
				System.out.println("Error: opcion invalida");
				intentos--;
				break;
			}
			intentos++;
		}while(opcion!=4 && intentos!=INTENTOSMAX);

	}

	//Metodo sonar que detecta si hay algun barco alrededor
	public static int sonar(int[] posicion, int[] barco1, int[] barco2, int[] barco3, int[] barco4) {
		//Constantes, la primera constante RECORRIDOMAXIMO sirve para indicar cuantas casillas se va a recorrer
		//Mientras que las otras dos guardan la posicion de fila y columna desde las que se va a empezar a recorrer (le he colocado -1 para que en vez de empezar
		//Por ejemplo en 6 empiencen las dos en 5)
		final int RECORRIDOMAXIMO=3, RECORRERFILA=posicion[0]-1, RECORRERCOLUMNA=posicion[1]-1;
		//Declaramos e inicializamos variable en el que se guardara cuantos barcos hay al rededor
		int contador=0;
		//For para recorrer la fila -1
		for (int i = RECORRERFILA; i < RECORRERFILA+RECORRIDOMAXIMO; i++) {
			//For para recorrer la columna -1
			for (int j = RECORRERCOLUMNA; j < RECORRERCOLUMNA+RECORRIDOMAXIMO; j++) {
				//Si en i y j coinciden con la posicion exacta de un barco el contador suma
				if(barco1[0]==i && barco1[1]==j || barco2[0]==i && barco2[1]==j ||
						barco3[0]==i && barco3[1]==j || barco4[0]==i && barco4[1]==j) {
					//Aumentamos el contador
					contador++;
				}//Fin del if

			}//Fin del bucle interno
		}//Fin del bucle externo
		//Devolvemos el contador
		return contador;
	}//Fin de metodo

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
