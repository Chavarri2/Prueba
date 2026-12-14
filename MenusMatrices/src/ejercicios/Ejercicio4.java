package ejercicios;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 14/12/2026
 * Control de Inventario en Almacén Logístico. Un almacén dispone de 5 pasillos y 6 estanterías
 * por pasillo (int[5][6]), donde cada celda guarda la cantidad de unidades de un producto.
 * Implementa un menú:
 * 1. Mostrar el estado actual del almacén.
 * 2. Registrar entrada de mercancía (sumar unidades a una coordenada específica).
 * 3. Registrar salida de mercancía (restar unidades, impidiendo que el stock quede en negativo).
 * 4. Buscar huecos vacíos (mostrar coordenadas donde el stock sea 0).
 * 5. Reubicar stock: mover toda la mercancía de una estantería a otra vacía.
 * 6. Salir
 */
public class Ejercicio4 {

	public static void main(String[] args) {
		//Creamos objeto de la clase Scanner
		Scanner teclado=new Scanner(System.in);
		//Declaramos variables
		int[][] almacen=new int[5][6];
		//Llamamos al metodo para gestionar un almacen
		gestionAlmacen(teclado, almacen);
		
		//Salida por consola pra indicar el fin del programa
		System.out.println("Fin del programa");
		
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}

	private static void gestionAlmacen(Scanner teclado, int[][] almacen) {
		int opcion;
		do {
			opcion=menu(teclado);
			switch (opcion) {
			case 0:
				System.out.println("Saliendo del programa");
				break;
			case 1:
				mostrarAlmacen(almacen);
				break;
			case 2:
				System.out.println("Introduce el pasillo (0-4)");
				int pasilloEntrada=teclado.nextInt();
				System.out.println("Introduce el numero de la estanteria (0-5)");
				int estanteriaEntrada=teclado.nextInt();
				System.out.println("Introduce las unidades de entrada");
				int unidadesEntrada=teclado.nextInt();
				if(registrarEntrada(almacen, pasilloEntrada, estanteriaEntrada, unidadesEntrada)) {
					System.out.println("Entrada registrada exitosamente");
				}else {
					System.out.println("Entrada no registrada");
				}
				break;
			case 3:
				System.out.println("Introduce el numero depasillo (0-4)");
				int pasilloSalida=teclado.nextInt();
				System.out.println("Introduce el numero de la estanteria (0-5)");
				int estanteriaSalida=teclado.nextInt();
				System.out.println("Introduce las unidades de salida");
				int unidadesSalida=teclado.nextInt();
				if(registrarSalida(almacen, pasilloSalida, estanteriaSalida, unidadesSalida)) {
					System.out.println("Entrada registrada exitosamente");
				}else {
					System.out.println("Entrada no registrada");
				}
				break;
			case 4:
				mostrarCordenadasVacias(almacen);
				break;
			case 5:
				System.out.println("Introduce el numero de pasillo de origen (0-4)");
				int pasilloOrigen=teclado.nextInt();
				System.out.println("Introduce el numero de la estanteria (0-5)");
				int estanteriaOrigen=teclado.nextInt();
				System.out.println("Introduce el numero de pasillo (0-4)");
				int pasilloDestino=teclado.nextInt();
				System.out.println("Introduce el numero de la estanteria (0-5)");
				int estanteriaDestino=teclado.nextInt();
				if(reubicarStock(almacen, pasilloOrigen, estanteriaOrigen, pasilloDestino, estanteriaDestino)) {
					System.out.println("Reubicacion exitosa");
				}else {
					System.out.println("No se ha podido reubicar el stock");
				}
				break;
			default:
				System.out.println("Error: no existe la opcion selecionada");
				break;
			}
		}while(opcion!=0);

	}

	//Metodo para mostrar el menu
	public static int menu(Scanner teclado) {
		int opcion;
		System.out.println("Introduce una opcion: \n"
				+ "0. Salir\n"
				+ "1. Mostrar el estado actual del almacén\n"
				+ "2. Registrar entrada de mercancía\n"
				+ "3. Registrar salida de mercancía\n"
				+ "4. Buscar huecos vacíos\n"
				+ "5. Reubicar stock: mover toda la mercancía de una estantería a otra vacía\n");
		System.out.print("=>> ");
		opcion= teclado.nextInt();
		return opcion;
	}

	//Metodo para mover el contenido de una estanteria a otra pero que este vacia
	public static boolean reubicarStock(int[][] matriz, int pasillo1, int estanteria1, int pasillo2, int estanteria2) {
		if(matriz[pasillo2][estanteria2]==0) {
			matriz[pasillo2][estanteria2]=matriz[pasillo1][estanteria1];
			matriz[pasillo1][estanteria1]=0;
			return true;
		}else {
			return false;
		}
	}

	//Metodo para mostrar huecos vacios
	public static void mostrarCordenadasVacias(int[][] matriz) {
		System.out.println("Coordenadas vacias: ");
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				if(matriz[i][j]==0) {
					System.out.print("[ "+i+" "+j+" ]"+"\t");
				}
			}
			System.out.println();
		}
	}

	//Metodo para registrar la salida de la mercancia
	public static boolean registrarSalida(int[][] almacen, int pasillo, int estanteria, int unidades) {
		if(unidades>=0 && pasillo >=0 && pasillo<almacen.length
				&& estanteria >=0 && pasillo<almacen[0].length 
				&& unidades<=almacen[pasillo][estanteria]) {
			almacen[pasillo][estanteria]= almacen[pasillo][estanteria] - unidades;
			return true;
		}else {
			return false;
		}
	}

	//Metodo para registrar la entrada de mercancia
	public static boolean registrarEntrada(int[][] almacen, int pasillo, int estanteria, int unidades) {
		if(unidades>=0 && pasillo >=0 && pasillo<almacen.length
				&& estanteria >=0 && pasillo<almacen[0].length) {
			almacen[pasillo][estanteria]= almacen[pasillo][estanteria] + unidades;
			return true;
		}else {
			return false;
		}
	}

	//Metodo para mostrar el almacen
	public static void mostrarAlmacen(int[][] almacen) {
		for (int i = 0; i < almacen.length; i++) {
			for (int j = 0; j < almacen[i].length; j++) {
				System.out.print(almacen[i][j]+"\t");
			}
			System.out.println();
		}
	}
}
