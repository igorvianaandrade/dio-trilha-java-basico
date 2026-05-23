package equipamentos.multifuncional;

import equipamentos.aparelhotelefonico.AparelhoTelefonico;
import equipamentos.navegadornainternet.NavegadornaInternet;
import equipamentos.reprodutomusical.ReprodutorMusical;

public class IPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadornaInternet{

	@Override
	public void tocar() {
		System.out.println("IPhone tocar...");
	}

	@Override
	public void pausar() {
		System.out.println("IPhone pausar...");

	}

	@Override
    public void selecionarMusica(String musica) {
        System.out.println("IPhone selecionar música: " + musica);

    }
 
    @Override
    public void ligar(String numero) {
    	System.out.println("IPhone ligar: " + numero);
    
    }
    
    @Override
    public void atender() {
    	System.out.println("IPhone atender");
    
    }
    
    @Override
    public void iniciarCorreioVoz() {
        System.out.println("IPhone iniciarCorreioVoz");

    }
    
    @Override
    public void exibirPagina(String url) {
    	System.out.println("IPhone exibirPagina: " + url);
    
    }
    
    @Override
    public void adicionarNovaAba() {
    	System.out.println("IPhone adicionarNovaAba");
    
    }
    
    @Override
    public void atualizarPagina() {
    	System.out.println("IPhone atualizarPagina");
    
    }

}
