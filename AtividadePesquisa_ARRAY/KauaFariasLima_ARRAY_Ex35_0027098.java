package AtividadePesquisa_ARRAY;

public class KauaFariasLima_ARRAY_Ex35_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		int[] num = {4,2,3,50,40,28,71,125,38,67};
		int pares = 0;
		
		for(int x = 0; x <num.length;x++) {
			if(num[x] % 2 == 0) {
				pares++;
			}
		}
		
		System.out.println("Quantidade de números pares: " + pares);

	}

}
