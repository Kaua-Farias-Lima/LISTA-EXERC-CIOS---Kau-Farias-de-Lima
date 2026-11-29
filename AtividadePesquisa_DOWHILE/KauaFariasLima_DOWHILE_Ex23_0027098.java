package AtividadePesquisa_DOWHILE;

import java.util.Scanner;

public class KauaFariasLima_DOWHILE_Ex23_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		int num = 0;
		do {
			System.out.println("Menu: \n 1.Cadastro \n 2.Inicio \n 3.Sair");
			num = scn.nextInt();
		}while(num != 3);
		
		System.out.println("Saindo do programa...");

	}

}
