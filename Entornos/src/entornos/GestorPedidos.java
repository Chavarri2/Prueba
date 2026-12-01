package entornos;

import java.util.ArrayList;
import java.util.List;
/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 27/11/2026
 * 
 */
public class GestorPedidos {
	
	//Atributos de la clase
	
	private static final double IVA_GENERAL = 0.21;    
	//private int codigoPostalAlmacen = 50001;
	private List<Double> historialVentas;    
	
	/**
	 * Contructor vacio
	 */
	
	public GestorPedidos() {        
		this.historialVentas = new ArrayList<>();    
	}    
	
	/**
	 * Metodo para calcular el precio total de un pedido
	 * @param preciosProductos es una lista que tiene el precio de cada producto
	 * @param esClienteVip nos indica si es cliente vip para aplicar un descuento
	 * @return devuelve el precio total del pedido con iva y si aplica descuento
	 */
	public double calcularTotalPedido(List<Double> preciosProductos, boolean esClienteVip) {       
		//Declaramos variables
		double total = 0.0;        
		double descuentoAplicado = 0.0;   
		
		//Condicional if si la lista es vacia o null devuelve 0.0 como precio total
		if (preciosProductos == null || preciosProductos.isEmpty()) {
			return 0.0;
		}            
		
		//Bucle for que recorre la longitud de la lista
		for (int i = 0; i < preciosProductos.size(); i++) {            
			Double precioActual = preciosProductos.get(i);            
			//If para comprobar que el precio actual no sea negativo
			if (precioActual < 0.0){
				//el precio actual quedara en 0
				precioActual = 0.0;
			}
			//El total suma el precio actual mas lo que se haya guardado anteriormente en el total
			total = total + precioActual;        
		}
		//If anidado que entra si el cliente es vip
		if (esClienteVip == true) {
			//Y si el total supera los 100
			if (total > 100.0) {
				//Se aplica un descuento del 15% y se guarda en despuento aplicado
				descuentoAplicado = total * 0.15;            
			}        
		}
		//Declaramos una variable de tipo doble en la que se guarda el total menos el descuento (es decir se lo aplicamos)
		double subtotal = (total - descuentoAplicado);
		//En esta variable le aplicamos el iva
		double totalConIva = subtotal + (subtotal * IVA_GENERAL);
		//Lo añadimos a la lista historialVentas
		historialVentas.add(totalConIva);
		//Devolvemos el total completo con iva aplicado y todo lo necesario
		return totalConIva;    
	}
	/**
	 * Metodo que genera un ticket de resumen
	 * @param nombreCliente es el nombre del usuario
	 * @param importeFinal es el precio que tiene que pagar
	 * @return devuelve el ticket
	 */
	public String generarResumenTicket(String nombreCliente, double importeFinal) {
		//Declaramos variable y la inicializamos
		String ticket = "----------\n----------";
		/*//Añade separadores al ticket, exactamente 2
		for (int i = 0; i < 3; i++) {
			//crea una variable llamada separador en el que guarda guiones que hacen de separador
			String separador = new String("----------");
			//Agraga los separadores al ticket y hace un salto de linea
			ticket = ticket + separador + "\n";        
		}*/
		//El ticket guarda el nombre del cliente y el total a pagar
		ticket = ticket + "Cliente: " + nombreCliente + "\n"
				+ "Total a pagar: " + importeFinal + " EUR\n";
		//Devuelve el ticket
		return ticket;   
	}
	
	/**
	 * Metodo para comprobar si se aplica envio gratuito
	 * @param importe es el precio que el usuario pagara
	 * @return devuelve true si el envio es gratuito sino false
	 */
	public boolean esEnvioGratuito(double importe) {   
		//Si el importe es igual o mayor a 50 devuelve true
		if (importe >= 50.0) {            
			return true;
		//Sino devuelve false
		} else {           
			return false;        
		}    
	}
} 