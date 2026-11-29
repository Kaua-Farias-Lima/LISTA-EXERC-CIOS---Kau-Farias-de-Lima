package AtividadePesquisa_ARRAY;

public class KauaFariasLima_ARRAY_Ex34_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		int[] num = {4,2,3,50,40,28,72,122,38,66};
		int maior = 0;
		
		for(int x = 0; x <num.length;x++) {
			if(num[x] > maior) {
				maior = num[x];
			}
		}
		
		System.out.println(maior);

	}

}
