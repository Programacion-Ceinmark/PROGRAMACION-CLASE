package tema_3_repasoMix;

import java.util.Random;

public class ManipularArray {

	public static void mostrarArray(int[] v){
		System.out.print("[ ");
		for (int i = 0; i < v.length; i++) {
			System.out.print(v[i]);
			if (i < v.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.print(" ]");
	}
	
	public static int[] invertirArray(int[] v){
		
	}
	
	public static void rotarDerecha(int[] v){
		
	}
	
	public static void main(String[] args) {
		Random generador = new Random();
		int[] numeros = new int[8];
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = generador.nextInt(50);
		}
		
		System.out.print("ORIGINAL: ");
		mostrarArray(numeros);
	}

}
