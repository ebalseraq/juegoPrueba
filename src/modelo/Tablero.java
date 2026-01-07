package modelo;

import java.util.Arrays;

public class Tablero {
	private boolean matriz[][];
	private int filas;
	private int columnas;
	
	public Tablero(int filas, int columnas) {
		super();
		this.filas = filas;
		this.columnas = columnas;
		this.matriz=new boolean[filas][columnas];
	}

	@Override
	public String toString() {
		return "Tablero [matriz=" + Arrays.toString(matriz) + ", filas=" + filas + ", columnas=" + columnas + "]";
	}
	
	
	
	
	
	
	

}
