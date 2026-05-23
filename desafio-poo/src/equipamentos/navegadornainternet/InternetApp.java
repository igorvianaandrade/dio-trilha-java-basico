package equipamentos.navegadornainternet;

public class InternetApp implements NavegadornaInternet{

	@Override
	public void exibirPagina(String url) {
		System.out.println("InternetApp exibirPagina: " + url);
	}

	@Override
	public void adicionarNovaAba() {
		System.out.println("InternetApp adicionarNovaAba");
	}

	@Override
	public void atualizarPagina() {
		System.out.println("InternetApp atualizarPagina");

	}

}
