package ejercicio3ANombres;

import java.util.Scanner;

/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 4/12/2026
 * Ejercicio 3: cuenta cuantas letras tiene un nombre y los une intercalando letras
 */
public class Ejercicio3 {

	public static void main(String[] args) {
		//Creamos objeto de la clase Scanner
		Scanner teclado=new Scanner(System.in);
		//Declaramos e Inicializamos variables
		String nombre1,nombre2;
		
		//Salida y entrada de datos
		System.out.println("Introduce un primer nombre");
		nombre1=teclado.nextLine();
		System.out.println("Introduce un segundo nombre");
		nombre2=teclado.nextLine();
		
		System.out.println(nombre1+" Tiene "+nombre1.replace(" ", "").length()+" caracteres");
		System.out.println(nombre2+" Tiene "+nombre2.replace(" ", "").length()+" caracteres");
		
		nombre1=nombre1.toLowerCase().replace(" ", "");
		nombre2=nombre2.toLowerCase().replace(" ", "");
		System.out.println(unionNombres(nombre1, nombre2));
		//Cerramos objeto de la clase Scanner
		teclado.close();
	}
	//Metodo para unir nombres
	public static String unionNombres(String nombre1, String nombre2) {
		String nombre="";
		int recorrer=nombre1.length();
		if(nombre1.length()<1 && nombre2.length()<1) {
			return null;
		}
		if(nombre1.length()<nombre2.length()) {
			recorrer=nombre2.length();
		}
		for (int i = 0; i < recorrer; i++) {
			if(nombre2.length()>i && nombre1.length()>i) {
				nombre=nombre+nombre1.charAt(i)+nombre2.charAt(i);
			}else if(nombre1.length()>i) {
				nombre+=nombre1.charAt(i);
			}else {
				nombre+=nombre2.charAt(i);
			}
		}
		return nombre;
	}

}

