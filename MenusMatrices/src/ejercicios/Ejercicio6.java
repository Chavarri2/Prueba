package ejercicios;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 17/12/2026
 * Máquina Expendedora Inteligente. Simula una máquina expendedora con 4 bandejas y 4
 * carriles por bandeja ([4][4]). Utiliza dos matrices paralelas (String para nombre y int para stock)
 * y un array de double para el precio de cada bandeja:
 * 1. Mostrar escaparate completo (código de posición, nombre, precio y stock).
 * 2. Comprar producto (pedir código, solicitar importe, verificar stock y devolver el cambio exacto).
 * 3. Modo técnico (requiere PIN): reponer stock de un carril concreto.
 * 4. Modo técnico: cambiar el nombre de un producto y el precio de su bandeja.
 * 5. Consultar caja total acumulada.
 * 6. Apagar máquina.
 */
public class Ejercicio6 {

	public static void main(String[] args) {
		//Creamos objeto de la clase Scanner
		Scanner teclado=new Scanner(System.in);
		String[][] maquinaExpendedoraNombres=new String[4][4];
		int[][] maquinaExpendedoraNumeros=new int[4][4];
		
		
		
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}

}
