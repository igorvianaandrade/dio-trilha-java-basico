package equipamentos.reprodutomusical;

public class IPodApp implements ReprodutorMusical{

	@Override
	public void tocar() {
		System.out.println("IPodApp tocar");
	}

	@Override
	public void pausar() {
		System.out.println("IPodApp pausar");
		
	}

	@Override
	public void selecionarMusica(String musica) {
		System.out.println("IPodApp selecionar música: " + musica);

	}

}
