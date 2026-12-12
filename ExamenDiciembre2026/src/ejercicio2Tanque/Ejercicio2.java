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
		char signo='%';
		//Salida y entrada de datos
		System.out.print("Introduce la letra del Tanque (A-Z): ");
		tanque=teclado.nextLine();
		tanque=tanque.toUpperCase();
		System.out.print("\nIntroduce la capacidad del tanque: ");
		capacidad=Integer.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce los litros actuales del tanque: ");
		litrosActuales=Integer.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce el numero de peces: ");
		numeroPeces=Integer.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce la comida (Kg): ");
		comidaDisponible=Double.valueOf(teclado.nextLine());
		System.out.print("\nIntroduce la temperatura: ");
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
		llenadoRedondeado= (int)(((double)litrosActuales/capacidad*100));
		necesita=calcularComidaQueFalta(numeroPeces, comidaDisponible);
		pecesComenHoy=(int) (comidaDisponible*numeroPeces/(necesita+comidaDisponible));
		System.out.println();
		lanzarAlarma(alarma, llenado);
		System.out.printf("PANEL DEL OCEANOGRAFICO\ntanque\t\t\t%S\nPosicion en la ronda \t%d\nTanque Siguiente\t%S\nLlenado\t\t\t%.1f\t%c\nLlenado Redondeado\t%d\t%c\nPeces que comen hoy\t%d\t\nComida que falta\t%.2f\tKg\nTemperatura de la sonda\t%.2f\tºC\nAlarma de nivel\t\t%d",tanque, posicion,tanqueSiguiente,llenado,signo, llenadoRedondeado,signo, pecesComenHoy,necesita,temperatura,alarmaGuardada);

		//Cerramos objeto de la clase Scanner
		teclado.close();
	}
	//Metodo para lanzar la alarma
	public static void lanzarAlarma(boolean alarma, double llenado) {
		if(alarma==true&& llenado<20) {
			System.out.println("¡¡¡¡ALARMA!!!! HAY QUE LLENAR EL TANQUE");
		}
	}

	//Metodo para calcular comida que le falta a los peces
	public static double calcularComidaQueFalta(int peces, double comidaKg) {
		final double comidaPorPez=0.2;
		if(comidaKg/(double)peces<0.2) {
			return comidaPorPez*peces-comidaKg;
		}else {
			return 0.0;
		}
	}
}

