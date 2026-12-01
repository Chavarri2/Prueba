package ejercicios;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 27/11/2026
 * Calculadora de Operaciones Matriciales. Crea un programa que inicialice una matriz cuadrada
 * de 4×4 con números enteros aleatorios entre 1 y 50. Muestra un menú continuo en consola
 * con las siguientes opciones:
 * 1. Mostrar la matriz formateada por filas y columnas.
 * 2. Sumar una fila específica elegida por el usuario (validando que el índice exista).
 * 3. Sumar una columna específica elegida por el usuario.
 * 4. Calcular la suma de la diagonal principal y de la diagonal inversa.
 * 5. Calcular la media aritmética de todos los elementos.
 * 6. Salir.
 */
public class Ejercicio1 {

	public static void main(String[] args) {
		//Creamos objeto de la clase Scanner
		Scanner teclado=new Scanner(System.in);
		//Declaramos variables
		int[][] matriz=new int[4][4];
		//Llamamos al metodo rellenar matriz para que le de valores aleatorios entre el 1 y el 50 a cada uno de sus elementos
		rellenarMatriz(matriz);
		//Llamamos al metodo que gestiona al menu y sus opciones
		gestionarMenu(teclado, matriz);
		//Mensaje para indicar la finalizacion del programa
		System.out.println("Fin del programa");
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}

	//Metodo para gestionar el menu
	public static void gestionarMenu(Scanner teclado, int[][] matriz) {
		int opcion;
		do {
			menu();
			opcion=teclado.nextInt();
			switch (opcion) {
			case 0: 
				System.out.println("Ha decidido salir");
				break;
			case 1: 
				mostrarMatriz(matriz);
				break;
			case 2: 
				System.out.println("Introduce la fila (La primera fila es 0)");
				int fila=teclado.nextInt(), sumaFila;
				sumaFila=sumarElementosFila(fila, matriz);
				if(sumaFila!=-1) {
					System.out.println("La suma de los elementos dentro de la fila es: "+sumaFila);
				}else {
					System.out.println("La fila selecionada esta fuera de rango");
				}
				break;
			case 3: 
				System.out.println("Introduce la columna (La primera columna es 0)");
				int columna=teclado.nextInt(), sumaColumna;
				sumaColumna=sumarElementosColumna(columna, matriz);
				if(sumaColumna!=-1) {
					System.out.println("La suma de los elementos dentro de la columna es: "+sumaColumna);
				}else {
					System.out.println("La columna selecionada esta fuera de rango");
				}
				break;
			case 4: 
				System.out.println("La suma de los elementos de la diagonal principal es: "+sumaDiagonalPrincipal(matriz));
				System.out.println("La suma de los elementos de la diagonal secundaria es: "+sumaDiagonalSecundaria(matriz));
				break;
			case 5: 
				System.out.println("La media es: "+mediaElementosMatriz(matriz));
				break;
			default:
				System.err.println("Error la opcion introducida no es valida");
			}

		}while(opcion!=0);
	}
	
	//Metodo para sumar la diagonal secundaria
	public static int sumaDiagonalSecundaria(int[][] matriz) {
		int sumaDiagonal=0;
		for (int i = 0; i < matriz.length; i++) {
			sumaDiagonal=sumaDiagonal+matriz[i][matriz[i].length-1-i];
		}
		return sumaDiagonal;
	}
	
	//Metodo para sumar la diagonal principal
	public static int sumaDiagonalPrincipal(int[][] matriz) {
		int sumaDiagonal=0;
		for (int i = 0; i < matriz.length; i++) {
			sumaDiagonal=sumaDiagonal+matriz[i][i];
		}
		return sumaDiagonal;
	}
	
	//Metodo para calcular la media de todos los elementos de una matriz
	public static double mediaElementosMatriz(int[][] matriz) {
		double sumaElementos=0.0;
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[0].length; j++) {
				sumaElementos=sumaElementos+matriz[i][j];
			}
		}
		return sumaElementos/(double)(matriz.length*matriz[0].length);
	}
	//Metodo para sumar elementos de una columna especifica
	public static int sumarElementosColumna(int columna, int[][] matriz) {
		int sumaElementos=0;
		if(columna<0 || columna>=matriz[0].length) {
			return -1;
		}
		for (int i = 0; i < matriz.length; i++) {
			sumaElementos=sumaElementos+matriz[i][columna];
		}
		return sumaElementos;
	}

	//Metodo para sumar elementos de una fila especifica
	public static int sumarElementosFila(int fila, int[][] matriz) {
		int sumaElementos=0;
		if(fila<0 || fila>=matriz.length) {
			return -1;
		}
		for (int i = 0; i < matriz[0].length; i++) {
			sumaElementos=sumaElementos+matriz[fila][i];
		}
		return sumaElementos;
	}

	//Metodo para mostrar matriz
	public static void mostrarMatriz(int[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.print(matriz[i][j]+"\t");
			}
			System.out.println();
		}
	}

	//Metodo para mostrar un menu
	public static void menu() {
		System.out.println("Introduzca una opcion: \n"
				+ "0. Salir.\n"
				+ "1. Mostrar la matriz formateada por filas y columnas.\n"
				+ "2. Sumar una fila específica.\n"
				+ "3. Sumar una columna específica.\n"
				+ "4. Calcular la suma de la diagonal principal y de la diagonal inversa.\n"
				+ "5. Calcular la media aritmética de todos los elementos.\n");
	}

	//Metodo para rellenar el tablero con guiones 
	public static void rellenarMatriz(int[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				matriz[i][j]=(int)(Math.random()*50+1);
			}
		}
	}
}