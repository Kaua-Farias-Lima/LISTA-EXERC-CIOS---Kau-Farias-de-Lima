package AtividadePesquisa_FOR;

import java.util.Scanner;

public class KauaFariasLima_FOR_Ex28_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn= new Scanner(System.in);
		System.out.println("Insira um número");
		int num = scn.nextInt();
		
		for(int x = 1;x <=10; x++) {
			System.out.println(num + "x" + x + "=" + num*x);
		}

	}

}
