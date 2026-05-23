package equipamentos.aparelhotelefonico;

public class PhoneApp implements AparelhoTelefonico{

	@Override
	public void ligar(String numero) {
		System.out.println("PhoneApp ligar: " + numero);
	}

	@Override
	public void atender() {
		System.out.println("PhoneApp atender");
	}

	@Override
	public void iniciarCorreioVoz() {
		System.out.println("PhoneApp iniciarCorreioVoz");
	}
}
