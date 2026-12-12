package ejercicio1AdivinarPalabra;

import java.util.Scanner;

/**
 * @author Carlos
 * @version 1.0
 * @since 5/12/2026
 * Ejercicio 1: Juego de adivinar una palabra
 */
public class Ejercicio1 {
	//Creamos objeto de la clase Scanner
	static Scanner teclado= new Scanner(System.in);
	public static void main(String[] args) {
		//Declaramos e inicializamos Contante
		final int INTENTOS=5;
		//Declaramos e inicializamos variables
		String[] palabras= {"ALFIL","TORRE","REINA","AROMA","ANAND"};
		String[][] jugadas=new String[5][5];
		int eleccion=(int)(Math.random()*palabras.length), opcion, intentos=0;
		String palabraElegida=palabras[eleccion], nombre="";
		IniciarJugadas(jugadas);
		do {
			if(nombre.equals("")) {
				System.out.println("Introduce tu nombre");
				nombre=teclado.nextLine();
			}
			opcion=leerMenu();
			switch (opcion) {
			case 0:
				System.out.println("Saliendo ...");
				break;
			case 1:
				System.out.println("Comenzamos con la partida");
				System.out.println("-------------------------\n"+"Hola "+nombre+" Tienes "+(INTENTOS-intentos)+" Intentos"+"\n-------------------------");
				System.out.println("Intento "+(intentos+1));
				if(jugar(jugadas, palabraElegida, intentos)) {
					System.out.println("Felicidades has ganado en "+(intentos+1)+" intentos");
					opcion=0;
				}else {
					mostrarJugada(jugadas, intentos+1);
				}
				intentos++;
				break;
			case 2:
				System.out.println("Realizando reinicio....");
				eleccion=(int)(Math.random()*palabras.length);
				palabraElegida=palabras[eleccion];
				intentos=0;
				IniciarJugadas(jugadas);
				break;
			default:
				System.out.println("Error: La opcion elegida no es valida");
				break;
			}
		}while(opcion!=0 && intentos!=INTENTOS);

		System.out.println("Fin del programa");
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}

	//Metodo para jugar
	public static boolean jugar(String[][] jugadas, String palabra, int jugadaActual) {
		String palabraJugador;
		System.out.println();
		System.out.print("Introduce una palabra: ");
		palabraJugador=teclado.nextLine();
		System.out.println();
		palabraJugador=palabraJugador.toUpperCase();
		int recorrido=palabra.length();
		if(palabraJugador.length()<palabra.length()) {
			recorrido=palabraJugador.length();
		}
		for (int i = 0; i < recorrido; i++) {
			if(palabraJugador.charAt(i)==palabra.charAt(i)) {
				jugadas[jugadaActual][i]=String.valueOf(palabra.charAt(i));
			}
		}
		if(palabraJugador.equals(palabra)) {
			return true;
		}else {
			return false;	
		}
	}

	//Metodo para iniciar jugadas
	public static void IniciarJugadas(String[][] jugadas) {
		for (int i = 0; i < jugadas.length; i++) {
			for (int j = 0; j < jugadas[i].length; j++) {
				jugadas[i][j]="_ ";
			}
		}
	}

	//Metodo para leer el menu
	public static int leerMenu() {
		int opcion;
		System.out.println("Introduzca una opcion"
				+ "\n0.Salir"
				+ "\n1.Jugar"
				+ "\n2.Reiniciar");
		System.out.print("=>>");
		opcion=teclado.nextInt();
		teclado.nextLine();
		return opcion;
	}


	//Metodo para mostrar la jugada actual y las anteriores
	public static void mostrarJugada(String[][] jugada, int intentos) {
		for (int i = 0; i < intentos; i++) {
			System.out.print((i+1)+"ª: ");
			for (int j = 0; j < jugada[0].length; j++) {
				System.out.print(jugada[i][j]);
			}
			System.out.println();
		}
	}
}
