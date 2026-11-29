package AtividadePesquisa_ARRAY;

public class KauaFariasLima_ARRAY_Ex33_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		int[] notas = {5,7,4,1,8,5};
		int media = 0;
		int total = 0;
		for(int x=0;x<notas.length;x++) {
			
			total += notas[x];
		}
		media = total /notas.length;
		System.out.println("A média das notas é : " + media);
	}

}
