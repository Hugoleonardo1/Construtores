package MetodoConstrutor;

public class ConstrutorConsulta {

	public static void main(String[] args) {

		Consulta pessoa1 = new Consulta("29 de julho de 2026", "Luan", "Hugo");
		System.out.println(pessoa1.getData()+ "Dia ");
		System.out.println(pessoa1.getNomePaciente()+ " paciente ");
		System.out.println(pessoa1.getNomeDentista()+ " dentista ");
		System.out.println("-----------");

		Consulta pessoa2 = new Consulta("25 de Outubro de 2026", "Pietro", "Hugo");
		System.out.println(pessoa2.getData()+ "Dia ");
		System.out.println(pessoa2.getNomePaciente()+ " paciente ");
		System.out.println(pessoa2.getNomeDentista()+ " dentista ");
		System.out.println("-----------");


		Consulta pessoa3 = new Consulta("5 de Outubro de 2026", "Victor", "Hugo");
		System.out.println(pessoa3.getData()+ "Dia ");
		System.out.println(pessoa3.getNomePaciente()+ " paciente ");
		System.out.println(pessoa3.getNomeDentista()+ " dentista ");
		System.out.println("-----------");


	}

}
