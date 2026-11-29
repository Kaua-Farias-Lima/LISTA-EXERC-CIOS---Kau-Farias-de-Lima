package AtividadePesquisa_SWITCH;

import java.util.Scanner;

public class KauaFariasLima_SWITCH_Ex10_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Digite o seu turno de estudo:");
		System.out.println("[M] Matutino\n[V] Vespertino\n[N] Noturno");
		System.out.println("Opção: ");
		String turno = scn.next();
		
		switch(turno) {
			case "M":
				System.out.println("Turno matutino escolhido");
				break;
			case "V":
				System.out.println("Turno Vespertino escolhido");
				break;
			case "N":
				System.out.println("Turno noturno escolhido");
				break;
			default:
				System.out.println("Turno inválido! Digite apenas M, V ou N.");
	            break;
			
		}

	}

}
