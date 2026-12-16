package tema_3_repasoMix;

import java.util.Random;

public class AnalisisMatriz {

	public static void mostrarMatriz(int[][] tablero) {

		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero[i].length; j++) {
				System.out.print(tablero[i][j] + "\t");
			}
			System.out.println(); // equivale a "\n"
		}
	}

	public static int sumarFila(int[][] tablero, int numFila) {
		int suma = 0;
		for (int j = 0; j < tablero[numFila].length; j++) {
			suma += tablero[numFila][j];
		}
		return suma;
	}

	public static int sumarColumna(int[][] tablero, int numColumna) {
		int suma = 0;
		for (int i = 0; i < tablero.length; i++) {
			suma += tablero[i][numColumna];
		}
		return suma;
	}

	// coger [0,0](inicio),
	// e ir cogiendo el valor de la siguiente columna en la siguiente fila
	public static int sumarDiagonalPrincipal(int[][] tablero) {
		int suma = 0;
		for (int i = 0; i < tablero.length; i++) {
			suma += tablero[i][i];
		}
		return suma;
	}
	
	// coger [0,3](final 1ª fila),
	// e ir cogiendo el valor de la anterior columna en la siguiente fila
	public static int sumarDiagonalSecundaria(int[][] tablero) {
		int suma = 0;
		for (int i = 0; i < tablero.length; i++) {
			suma += tablero[i][tablero.length - 1 - i];
		}
		return suma;
	}

	public static int[][] trasponer(int[][] m_original){
		// guardamos las dimensiones de la original para crear la copia
		int filas = m_original.length;
		int cols = m_original[0].length;
		int[][] m_traspuesta = new int[cols][filas];
		
		// la relleno
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < cols; j++) {
				m_traspuesta[j][i] = m_original[i][j];
			}
		}
		return m_traspuesta;
	}
	
	public static void main(String[] args) {

		Random generador = new Random();
		int[][] matriz = new int[4][4];

		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				// genera números aleatorios entre 1 y 9
				matriz[i][j] = generador.nextInt(9) + 1;
			}
		}

		// 1er método
		System.out.println("Matriz original:");
		mostrarMatriz(matriz);

		// 2do método
		System.out.println("\nSuma de la 1ª fila: " + sumarFila(matriz, 0));
		System.out.println("Suma de la 3ª columna: " + sumarColumna(matriz, 2));
		
		// 3er método
		System.out.println("\nSuma de la DIAGONAL PRINCIPAL: " + sumarDiagonalPrincipal(matriz));
		System.out.println("Suma de la DIAGONAL SECUNDARIA: " + sumarDiagonalSecundaria(matriz));
		
		// 4º método
		System.out.println("\nMATRIZ TRASPUESTA: ");
		mostrarMatriz(trasponer(matriz));
	}

}
