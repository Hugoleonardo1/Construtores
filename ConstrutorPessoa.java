package MetodoConstrutor;

public class ConstrutorPessoa {

	public static void main(String[] args) {

		Pessoa jogador1 = new Pessoa("Messi", 36, 1.70, 19283656);
		Pessoa jogador2 = new Pessoa("Neymar", 33, 1.75, 19238756);
		Pessoa jogador3 = new Pessoa("Mbappe", 26, 1.78, 38945760);
		Pessoa jogador4 = new Pessoa("Vinicius Junior", 26, 1.76, 412350);

		System.out.println(jogador1.getNome());
		System.out.println(jogador1.getIdade() + " anos");
		System.out.println(jogador1.getAltura() + " de altura");
		System.out.println(jogador1.getCpf() + " é o seu cpf");
		System.out.println("-----------------");

		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getIdade() + " anos");
		System.out.println(jogador2.getAltura() + " de altura");
		System.out.println(jogador2.getCpf() + " é o seu cpf");
		System.out.println("-----------------");

		System.out.println(jogador3.getNome());
		System.out.println(jogador3.getIdade() + " anos");
		System.out.println(jogador3.getAltura() + " de altura");
		System.out.println(jogador3.getCpf() + " é o seu cpf");
		System.out.println("-----------------");

		System.out.println(jogador4.getNome());
		System.out.println(jogador4.getIdade() + " anos");
		System.out.println(jogador4.getAltura() + " de altura");
		System.out.println(jogador4.getCpf() + " é o seu cpf");

	}

}
