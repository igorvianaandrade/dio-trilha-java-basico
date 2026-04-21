# Desafio
          
GitHub: https://github.com/digitalinnovationone/trilha-java-basico/tree/main/desafios/sintaxe
        
        // Revise sobre terminal, main args e a classe Scanner
        
        //TODO: Usando launch.json, passe os argumentos para o programa e obtenha os valores usando args. 
        
        int numeroConta;
        String agencia;
        String nomeCliente;
        Double saldo;
        
        System.out.println("Olá, seja bem vindo ao Banco, vamos criar sua conta!");
        
        numeroConta = Integer.parseInt(args[0]);
        agencia = args[1];
        nomeCliente = args[2];
        saldo = Double.parseDouble(args[3]);
        
        System.out.println(
                "Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia +
                ", conta " + numeroConta +
                " e seu saldo " + saldo +
                " já está disponível para saque.");