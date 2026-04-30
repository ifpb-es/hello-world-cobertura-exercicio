package br.edu.ifpb.es.tt;

public class Exercicio08 {

	public static int multiplica(int y, int z) {
		int x = 0;
		while(z > 0) {
			if (ehÍmpar(z)) {
				x = x + y;
			}
			y = 2 * y;
			z = z / 2;
		}
		return x;
	}

	private static boolean ehÍmpar(int n) {
		return n % 2 != 0;
	}
	
}
