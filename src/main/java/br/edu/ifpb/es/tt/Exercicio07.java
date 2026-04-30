package br.edu.ifpb.es.tt;

public class Exercicio07 {

	public static int fatorial(int n) {
		int i = 1, F = 1;
		while(i <= n) {
			F *= i;
			i++;
		}
		return F;
	}
	
}
