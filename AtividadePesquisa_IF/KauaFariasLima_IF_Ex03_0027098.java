package AtividadePesquisa_IF;

import java.util.Scanner;

public class KauaFariasLima_IF_Ex03_0027098 {
	
	public static void main(String args[]) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		System.out.println("Insira a nota do Aluno: ");
		
		int nota = scn.nextInt();
		if(nota >= 7) {
			System.out.println("Aluno Aprovado");
		}else {
			System.out.println("Aluno Reprovado");
		}
	}
}
