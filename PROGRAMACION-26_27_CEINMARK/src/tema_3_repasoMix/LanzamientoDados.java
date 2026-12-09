package tema_3_repasoMix;

import java.util.Random;

public class LanzamientoDados {
	
	// Devuelve un array de enteros con la cantidad de apariciones de cada número
	public static int[] simularLanzamientos(int veces){
		Random generadorLanzamientos = new Random();
		int[] contadorVeces = new int[6];
		
		for (int i = 0; i < veces; i++) {
			// genera un nº del 0-5 (sabiendo que el 0 cuenta 1s, el 1 cuenta 2s, ...)
			int indiceCara = generadorLanzamientos.nextInt(6);
			contadorVeces[indiceCara]++;
		}
		return contadorVeces;
	}
	
	public static void mostrarGrafico(int[] frecuencias){
		for (int i = 0; i < frecuencias.length; i++) {
			System.out.print("Cara " + (i+1) + " (" + frecuencias[i] + "): ");
			// por cada 20 apariciones del nº, un *
			int numAsteriscos = frecuencias[i] / 20;
			for (int j = 0; j < numAsteriscos; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		int[] resultados = simularLanzamientos(1000);
		for (int i = 0; i < resultados.length; i++) {
			System.out.print(resultados[i] + " ");
		}
		System.out.println("\nFrecuencia después de las 1000 tiradas (un * = 20 apariciones):");
		mostrarGrafico(resultados);
	}
}
