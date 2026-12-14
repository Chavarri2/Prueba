package ejercicios;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 14/12/2026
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

		//Llamamos al metodo para rellenar la matriz
		rellenarMatriz(matriz);

		//Llamamos al metodo menu de gestion de estudiantes
		menuGestionEstudiantes(teclado, matriz);

		//Salida por consola que indica el fin del programa
		System.out.println("Fin del programa");

		//Cerramos objeto de la clase Scanner
		teclado.close();
	}
	
	private static void menuGestionEstudiantes(Scanner teclado, double[][] matriz) {
		int opcion;
		do {
			opcion=menu(teclado);
			switch (opcion) {
			case 0:
				System.out.println("Saliendo del programa");
				break;
			case 1:
				System.out.println("Introduzca el alumno (0-5)");
				int alumno=teclado.nextInt();
				System.out.println("Introduzca la materia (0-3)");
				int materia=teclado.nextInt();
				System.out.println("Introduzca la calificacion (0-10)");
				double calificacion=teclado.nextDouble();
				if(añadirNotaAlumno(matriz, alumno, materia, calificacion)) {
					System.out.println("La nota se añadio exitosamente");
				}else {
					System.out.println("La nota no se pudo añadir");
				}
				break;
			case 2:
				mostrarMatriz(matriz);
				break;
			case 3:
				System.out.println("Selecione el alumno del que quiere saber la media (0-5)");
				int alumnoElegido=teclado.nextInt();
				System.out.printf("La media del alumno es: %.2f\n",calcularMedia(matriz, alumnoElegido));
				break;
			case 4:
				System.out.println("Seleccione el modulo del que quiere saber la nota mas alta (0-3)");
				int moduloElegido=teclado.nextInt();
				System.out.println("El alumno con mejor media en ese modulo es el alumno "+alumnoMejorMediaModulo(matriz, moduloElegido));
				break;
			case 5:
				mostrarAlumnosAprobados(matriz);
				break;
			default:
				System.out.println("Error: la opcion introducida no es valida");
				break;
			}
		}while(opcion!=0);
	}

	//Metodo para rellenar la tabla de manera aleatoria
	public static void rellenarMatriz(double[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				matriz[i][j]=Math.random()*11;
			}
		}
	}

	//Metodo para mostrar los alumnos con todo aprobado
	public static void mostrarAlumnosAprobados(double[][] matriz) {
		final int APROBADO=5;
		for (int i = 0; i < matriz.length; i++) {
			boolean aprobado=true;
			for (int j = 0; j < matriz[i].length; j++) {
				if(matriz[i][j]<APROBADO) {
					aprobado=false;
				}
			}
			for (int j = 0; j < matriz[i].length && aprobado; j++) {
				if(j==0) {
					System.out.printf("Alumno %d: %.2f", i, matriz[i][j]);
				}else {
					System.out.printf(", %.2f", matriz[i][j]);
				}
			}
			if(aprobado) {
				System.out.println();
			}		
		}
	}

	//Metodo para mostrar el alumno con mayor media de un modulo
	public static int alumnoMejorMediaModulo(double[][] matriz, int modulo) {
		double mejorMedia=0.0;
		int alumno=0;
		for (int i = 0; i < matriz.length; i++) {
			if(mejorMedia< matriz[i][modulo]) {
				mejorMedia=matriz[i][modulo];
				alumno=i;
			}

		}
		return alumno;
	}

	//Metodo para calcular la media de un alumno
	public static double calcularMedia(double[][] matriz, int alumno) {
		int notasTotales=0;
		for (int i = 0; i < matriz[0].length; i++) {
			notasTotales+=matriz[alumno][i];
		}
		return notasTotales/matriz[0].length;
	}

	//Metodo para mostrar el menu
	public static int menu(Scanner teclado) {
		int opcion;
		System.out.println("Introduce una opcion: \n"
				+ "0. Salir\n"
				+ "1. Rellenar o modificar la nota de un alumno en un modulo\n"
				+ "2. Mostrar la tabla completa\n"
				+ "3. Calcular la media de alumno\n"
				+ "4. Mostrar que alumno tiene la nota mas alta\n"
				+ "5. Listar alumnos con todos los modulos aprobados\n");
		System.out.print("=>> ");
		opcion= teclado.nextInt();
		return opcion;
	}

	//Metodo para rellenar/modificar la nota de un alumno
	public static boolean añadirNotaAlumno(double[][] matriz, int alumno, int materia, double calificacion) {
		if(calificacion>=0.0 && calificacion<=10.0 && 
				alumno>= 0 && alumno < matriz.length &&
				materia>= 0 && materia < matriz[0].length) {
			matriz[alumno][materia]=calificacion;
			return true;
		}else {
			return false;
		}
	}

	//Metodo para mostrar matriz
	public static void mostrarMatriz(double[][] matriz) {
		System.out.println("Tabla de calificaciones: ");
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.printf("%.2f\t",matriz[i][j]);
			}
			System.out.println();
		}
	}
}