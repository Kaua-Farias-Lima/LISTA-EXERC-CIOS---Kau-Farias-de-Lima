package AtividadePesquisa_SWITCH;

import java.util.Scanner;

public class KauaFariasLima_SWITCH_Ex09_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);
		
		System.out.println("1.Cadastrar");
		System.out.println("2.Consultar");
		System.out.println("3.sair \n");
		System.out.println("Selecione a opção...");
		int opc = scn.nextInt();
		
		switch(opc) {
			case 1:
				System.out.println("Executando o cadastro de usuário...");
                break;
                
            case 2:
            	System.out.println("Buscando registros no sistema...");
                break;
                
            case 3:
            	System.out.println("Saindo do programa. Até logo!");
                break;
		}

	}

}
