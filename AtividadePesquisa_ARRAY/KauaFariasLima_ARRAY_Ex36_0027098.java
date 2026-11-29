package AtividadePesquisa_ARRAY;

public class KauaFariasLima_ARRAY_Ex36_0027098 {

	public static void main(String[] args) {
		System.out.println("ALUNO:Kauã Farias de Lima - RA:0027098");
		String[] comidas = {"Bolo", "milho","arroz","jujuba","carne"};
		
		System.out.println("\nLista de comidas antes:");
		for(int x = 0; x < comidas.length;x++) {
			System.out.println(comidas[x]);
		}
		
		comidas[2] = "feijão";
		
		System.out.println("\nLista de comidas depois:");
		for(int x = 0; x < comidas.length;x++) {
			System.out.println(comidas[x]);
		}

	}

}
