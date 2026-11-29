package AtividadePesquisa_SWITCH;

import java.util.Scanner;

public class KauaFariasLima_SWITCH_Ex11_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Digite o seu turno de estudo:");
		System.out.println("[+] Adição\n[-] Subtração\n[x] Multiplicação\n[/] Divisão");
		System.out.println("Opção: ");
		
		String opera = scn.next();
		
		switch(opera) {
			case "+":
				System.out.println("Adição escolhido");
				break;
			case "-":
				System.out.println("Subtração escolhido");
				break;
			case "x":
				System.out.println("Multiplicação escolhido");
				break;
			case "/":
				System.out.println("Divisão escolhido");
				break;
			default:
				System.out.println("Valor inválido! Digite apenas +, -, x ou /.");
	            break;
			
		}

	}

}
