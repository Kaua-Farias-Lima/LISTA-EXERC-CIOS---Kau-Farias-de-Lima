package AtividadePesquisa_DOWHILE;

import java.util.Scanner;

public class KauaFariasLima_DOWHILE_Ex24_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		
		Scanner scn = new Scanner(System.in);
		int num = 0;
		do {
			System.out.println("Digite um número positivo...");
			num = scn.nextInt();
		}while(num <0);
		
		System.out.println("Finalizado");
	}

}
