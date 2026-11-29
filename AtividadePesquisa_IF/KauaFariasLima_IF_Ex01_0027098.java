package AtividadePesquisa_IF;

import java.util.Scanner;

public class KauaFariasLima_IF_Ex01_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		System.out.println("Insira a idade...");
		
		int idade = scn.nextInt();
		if(idade >= 18) {
			System.out.println("Maior de idade!");
		}else {
			System.out.println("Menor de idade!");
		}
				
		
		

	}

}
