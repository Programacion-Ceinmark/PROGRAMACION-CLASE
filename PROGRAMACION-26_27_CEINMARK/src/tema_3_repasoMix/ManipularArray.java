package tema_3_repasoMix;

import java.util.Iterator;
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
		int[] invertido = new int[v.length];
		for (int i = 0; i < v.length; i++) {
			invertido[i] = v[v.length - 1 - i];
		}
		return invertido;
	}
	
	public static void rotarDerecha(int[] v){
		int ultimoNum = v[v.length - 1];
		// recorro el array del final a inicio
		for (int i = v.length - 1; i > 0; i--) {
			v[i] = v[i - 1];
		}
		v[0] = ultimoNum;
	}
	
	public static void main(String[] args) {
		Random generador = new Random();
		int[] numeros = new int[8];
		
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = generador.nextInt(50);
		}
		
		System.out.print("ORIGINAL: ");
		mostrarArray(numeros);
		
		int[] alReves = invertirArray(numeros);
		System.out.print("\nInvertido: ");
		mostrarArray(alReves);
		
		
		System.out.print("\nRotado: ");
		rotarDerecha(numeros);
		mostrarArray(numeros);
	}

}
