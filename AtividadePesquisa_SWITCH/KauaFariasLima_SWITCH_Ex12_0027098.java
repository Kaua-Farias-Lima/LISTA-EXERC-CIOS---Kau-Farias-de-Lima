package AtividadePesquisa_SWITCH;

import java.util.Scanner;

public class KauaFariasLima_SWITCH_Ex12_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		Scanner scn = new Scanner(System.in);

        System.out.print("Digite o conceito escolar do aluno (A, B, C, D ou F): ");
        String conceito = scn.next();

        switch (conceito) {
            case "A":
                System.out.println("Desempenho: Excelente! Parabéns.");
                break;
            case "B":
                System.out.println("Desempenho: Bom! Ótimo trabalho.");
                break;
            case "C":
                System.out.println("Desempenho: Regular. Pode melhorar.");
                break;
            case "D":
                System.out.println("Desempenho: Ruim. Precisa de mais dedicação.");
                break;
            case "F":
                System.out.println("Desempenho: Insuficiente/Reprovado. Procure ajuda ou tutoria.");
                break;
            default:
                System.out.println("Conceito inválido! Insira apenas A, B, C, D ou F.");
                break;
        }

	}

}
