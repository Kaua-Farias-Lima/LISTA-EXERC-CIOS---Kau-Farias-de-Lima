package AtividadePesquisa_IF;

import java.util.Scanner;

public class KauaFariasLima_IF_Ex04_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		System.out.println("Insira um número");
		
		int num = scn.nextInt();
		if(num % 2 == 0) {
			System.out.println("Número Par");
		}else {
			System.out.println("Número Impar");
		}

	}

}
