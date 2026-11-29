package AtividadePesquisa_FOR;

import java.util.Scanner;

public class KauaFariasLima_FOR_Ex29_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn= new Scanner(System.in);
		int fatorial = 1;
		System.out.println("Insira um número");
		for(int num = scn.nextInt(); num >= 1;num--) {
			fatorial *= num;
			
		}
		
		System.out.println(fatorial);
	}

}
