package estabelecimento;

import equipamentos.aparelhotelefonico.AparelhoTelefonico;
import equipamentos.aparelhotelefonico.PhoneApp;
import equipamentos.multifuncional.IPhone;
import equipamentos.navegadornainternet.NavegadornaInternet;
import equipamentos.navegadornainternet.InternetApp;
import equipamentos.reprodutomusical.IPodApp;
import equipamentos.reprodutomusical.ReprodutorMusical;

public class fabrica {
    public static void main(String[] args) {

        System.out.println("Testando IPhodApp!");
        IPodApp ipod = new IPodApp();

        ipod.tocar();
        ipod.pausar();
        ipod.selecionarMusica("Djavan - Asa");

        System.out.println("************************");

        System.out.println("Testando PhoneApp!");
        PhoneApp phone = new PhoneApp();

        phone.ligar("123456789");
        phone.atender();
        phone.iniciarCorreioVoz();

        System.out.println("************************");
         
        System.out.println("Testando navegador na internet!");
        InternetApp internet = new InternetApp();

        internet.exibirPagina("https://www.google.com");
        internet.adicionarNovaAba();
        internet.atualizarPagina();

        System.out.println("************************");

        System.out.println("Testando IPhone: Reprodutor Musical, Aparelho Telefônico e Navegador na Internet!");
        IPhone iph = new IPhone();
        
        ReprodutorMusical rm = iph;
        
        rm.tocar();
        rm.pausar();
        rm.selecionarMusica("Djavan - Azul");
        
        AparelhoTelefonico at = iph;
        at.ligar("987654321");
        at.atender();
        at.iniciarCorreioVoz();
        
        NavegadornaInternet ia = iph;
        ia.exibirPagina("https://www.youtube.com");
        ia.adicionarNovaAba();
        ia.atualizarPagina();

        }

}
