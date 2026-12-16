package ejercicio2Tanque;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 4/12/2026
 * Ejercicio 2: muestra los datos de un tanque
 */
public class Ejercicio2 {

	public static void main(String[] args) {
		//Creamos objeto de la clase Scanner
		Scanner teclado=new Scanner(System.in);
		//Declaramos e inicializamos ariables
		String tanque, tanqueSiguiente, cadena="ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
		int litrosActuales, capacidad, numeroPeces, posicion, pecesComenHoy,llenadoRedondeado;
		double temperatura, comidaDisponible, llenado, necesita;
		boolean alarma;
		byte alarmaGuardada=0;
		//Salida y entrada de datos
		System.out.print("Introduce la letra del Tanque (A-Z): ");
		tanque=teclado.nextLine();
		tanque=tanque.toUpperCase();
		System.out.print("\nIntroduce la capacidad del tanque: ");
		//Castiamos el la entrada de teclado a integer porque la variable es integer, sino daria error
		capacidad=Integer.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce los litros actuales del tanque: ");
		//Castiamos el la entrada de teclado a integer porque la variable es integer, sino daria error
		litrosActuales=Integer.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce el numero de peces: ");
		//Castiamos el la entrada de teclado a integer porque la variable es integer, sino daria error
		numeroPeces=Integer.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce la comida (Kg): ");
		//Castiamos el la entrada de teclado a double porque la variable es double, sino daria error
		comidaDisponible=Double.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce la temperatura: ");
		//Castiamos el la entrada de teclado a float porque la variable es double y asi lo pide el enunciado, sino daria error
		temperatura=Float.valueOf(teclado.nextLine());
		System.out.print("\nAlarma de nivel (si/no): ");
		if(teclado.nextLine().toLowerCase().equals("si")) {
			alarma=true;
			alarmaGuardada=1;
		}else {
			alarma=false;
		}
		posicion= cadena.indexOf(tanque)+1;
		tanqueSiguiente=String.valueOf(cadena.charAt(posicion));
		llenado=((double)litrosActuales/(double)capacidad*100);
		llenadoRedondeado= (int)Math.round(llenado);
		necesita=calcularComidaQueFalta(numeroPeces, comidaDisponible);
		pecesComenHoy=(int) (comidaDisponible*numeroPeces/(necesita+comidaDisponible));
		System.out.println();
		lanzarAlarma(alarma, llenado);
		System.out.println("+------------------------------+----------+--------+");
		System.out.printf("| %-28s | %-8s | %-6s |\n", "PANEL DEL OCEANOGRÁFICO","","");
		System.out.println("+------------------------------+----------+--------+");

		System.out.printf("| %-28s | %-8s | %-6s |\n", "Tanque", tanque, "");
		System.out.printf("| %-28s | %-8d | %-6s |\n", "Posición en la ronda", posicion, "");
		System.out.printf("| %-28s | %-8s | %-6s |\n", "Tanque siguiente", tanqueSiguiente, "");
		System.out.printf("| %-28s | %-8.1f | %-6s |\n", "Llenado", llenado, "%");
		System.out.printf("| %-28s | %-8d | %-6s |\n", "Llenado redondeado", llenadoRedondeado, "%");
		System.out.printf("| %-28s | %-8d | %-6s |\n", "Peces que comen hoy", pecesComenHoy, "");
		System.out.printf("| %-28s | %-8d | %-6s |\n", "Peces comidos por los demás", numeroPeces-pecesComenHoy, "");
		System.out.printf("| %-28s | %-8.2f | %-6s |\n", "Comida que falta", necesita, "kg");
		System.out.printf("| %-28s | %-8.2f | %-6s |\n", "Temperatura de la sonda", temperatura, "°C");
		System.out.printf("| %-28s | %-8d | %-6s |\n", "Alarma de nivel (guardada)", alarmaGuardada, "");
		System.out.printf("| %-28s | %-8d | %-6s |\n", "Peces en el tanque", numeroPeces, "");
		System.out.println("+------------------------------+----------+--------+");
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}
	//Metodo para lanzar la alarma
	public static void lanzarAlarma(boolean alarma, double llenado) {
		final int PORCENTAJEACTIVACION=20;
		if(alarma==true&& llenado<PORCENTAJEACTIVACION) {
			System.out.println("¡¡¡¡ALARMA!!!! HAY QUE LLENAR EL TANQUE");
		}
	}

	//Metodo para calcular comida que le falta a los peces
	public static double calcularComidaQueFalta(int peces, double comidaKg) {
		final double COMIDAPORPEZ=0.2;
		if(comidaKg/(double)peces<0.2) {
			return COMIDAPORPEZ*peces-comidaKg;
		}else {
			return 0.0;
		}
	}
}

