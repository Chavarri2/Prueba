package ejercicios;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 30/11/2026
 * Cuadrante de Calificaciones del Módulo. Crea un sistema para gestionar las notas de 6
 * alumnos en 4 módulos distintos (Programación, Bases de Datos, Lenguajes de Marcas y
 * Entornos) usando una matriz de double[6][4]. El menú debe permitir:
 * 1. Rellenar o modificar la nota de un alumno en un módulo concreto (validando que esté entre 0 y 10).
 * 2. Mostrar la tabla completa de calificaciones.
 * 3. Calcular la nota media de un alumno seleccionado.
 * 4. Mostrar qué alumno tiene la nota más alta en un módulo elegido.
 * 5. Listar los alumnos que tienen todos los módulos aprobados (nota ≥ 5).
 * 6. Salir.
 */
public class Ejercicio3 {

	public static void main(String[] args) {
		//Creamos objeto de la clase Scanner
		Scanner teclado=new Scanner(System.in);
		//Declaramos variables
		double matriz[][]=new double[6][4];

		//Cerramos objeto de la clase Scanner
		teclado.close();
	}

	//Metodo para mostrar el menu
	public static void menu() {
		System.out.println("Introduce una opcion: \n"
				+ "0. Salir"
				+ "1. Rellenar o modificar la nota de un alumno en un modulo"
				+ "2. Rellenar la tabla completa"
				+ "3. Calcular la media de alumno"
				+ "4. Mostrar que alumno tiene la nota mas alta"
				+ "5. Listar alumnos con todos los modulos aprobados");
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
}
