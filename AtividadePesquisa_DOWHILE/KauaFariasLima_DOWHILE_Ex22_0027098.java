package AtividadePesquisa_DOWHILE;

import java.util.Scanner;

public class KauaFariasLima_DOWHILE_Ex22_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn= new Scanner(System.in);
		System.out.println("Insira um número...");
		int num = scn.nextInt();
		int x =0;
		
		do {
			x++;
			System.out.println(num + "x" + x + "=" + num*x);
		}while(x < 10);

	}

}
