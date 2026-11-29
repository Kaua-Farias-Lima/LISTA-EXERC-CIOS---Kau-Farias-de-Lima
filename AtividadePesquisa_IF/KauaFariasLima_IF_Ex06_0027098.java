package AtividadePesquisa_IF;

import java.util.Scanner;

public class KauaFariasLima_IF_Ex06_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Cadastre uma senha...");
		String senhacadastrada = scn.next();
		
		
		System.out.println("Insira a sua senha: ");
		String senha = scn.next();
		
		if(senha.equals(senhacadastrada)) {
			System.out.println("Senha correta");
		}else {
			System.out.println("Senha Incorreta");
		}

	}

}
