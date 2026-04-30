package br.edu.ifpb.es.tt;

public class Exercicio09 {

	public static double potencia(int x, int y) {
		
		double p, z;
		if (y < 0) {
			p = -y;
		} else {
			p = y;
		}
		
		z = 1.0;
		
		while (p != 0) {
			z *= x;
			p -= 1;
		}
		
		if (y < 0) {
			z = 1 / z;
		}
		
		return z;
	}
	
}
