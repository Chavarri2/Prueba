package ejercicio3BJuegoAjedrez;
/**
 * @author Carlos Abraham Chavarri Valera
 * @version 1.0
 * @since 12/12/2026
 *  Ejercicio 3: Crear una clase jugador
 */
public class Jugador {
	//Constantes
	private final static int ELO_INICIAL = 1200;
	private final static int ELO_MINIMO = 100;
	private final static int PUNTOS_PARTIDA = 10;

	//Atributos
	private static int totalJugadores=0;
	private String nombre;
	private int elo;
	private int partidasGanadas;
	private int partidasPerdidas;
	private int tablas;

	//Constructures
	public Jugador(String nombre) {
		this.nombre=nombre;
		this.elo=Jugador.ELO_INICIAL;
		Jugador.totalJugadores++;
	}

	public Jugador(String nombre, int elo) {
		this.nombre=nombre;
		if(elo<Jugador.ELO_MINIMO) {
			this.elo=Jugador.ELO_MINIMO;
		}else {
			this.elo=elo;
		}
		Jugador.totalJugadores++;
	}
	
	//Metodo para saber el mejor jugador con mejor elo
	public static Jugador mejorElo(Jugador jugador1, Jugador jugador2) {
		if(jugador1.getElo()>jugador2.getElo()) {
			return jugador1;
		}else {
			return jugador2;
		}
	}
	
	//Metodo para calcular el porcentaje de victorias
	public double porcentajeVictorias() {
		int partidasJugadas= partidasGanadas+tablas+partidasPerdidas;
		if(partidasJugadas==0) {
			return 0.0;
		}
		return (double)partidasGanadas/(double)partidasJugadas*100;
	}

	//Metodo para registrar los resultados
	public boolean registrarResultado(String resultado) {
		resultado=resultado.toUpperCase();
		if(resultado.equals("G")) {
			this.partidasGanadas++;
			this.elo+=PUNTOS_PARTIDA;
			return true;
		}else if(resultado.equals("P")) {
			this.partidasPerdidas++;
			elo-=PUNTOS_PARTIDA;
			if(elo<ELO_MINIMO) {
				elo=ELO_MINIMO;
			}
			return true;
		}else if(resultado.equals("T")){
			this.tablas++;
			return true;
		}
		return false;
	}
	
	//Getters
	public String getNombre() {
		return nombre;
	}

	public int getElo() {
		return elo;
	}
	
	public static int getTotalJugadores() {
		return totalJugadores;
	}
	
	//toString
	@Override
	public String toString() {
		return "Jugador "+nombre+" (ELO "+elo+") - "
				+"G: "+ partidasGanadas
				+" P: "+ partidasPerdidas
				+" T: "+ tablas;
	}
	
}
