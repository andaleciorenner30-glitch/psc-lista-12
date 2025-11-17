public class TesteEncapsulamento {

    public static void main(String[] args) {

        System.out.println("--- Teste de Encapsulamento da Conta Bancária ---");
        System.out.println("-------------------------------------------------");
        
        // 1. Cria uma nova instância de ContaBancaria
        ContaBancaria conta = new ContaBancaria();

        // 2. Tente acessar e modificar os atributos diretamente
        // -> DESCOMENTE AS LINHAS ABAIXO PARA VER O ERRO DE COMPILAÇÃO
        /*
        conta.numeroConta = "9999-9"; // ERRO: The field ContaBancaria.numeroConta is not visible
        conta.saldo = 500.00;        // ERRO: The field ContaBancaria.saldo is not visible
        */
        System.out.println("Acesso direto aos atributos privados ('numeroConta', 'saldo', 'titular') bloqueado com sucesso (Erro de Compilação).");
        System.out.println("-------------------------------------------------");

        // 3. Use os Setters para inicializar os atributos com validação
        System.out.println("-> Inicialização da Conta:");
        conta.setNumeroConta("0001-5");
        conta.setTitular("Maria Oliveira");
        
        // Tentativas de Setters inválidos (Validação)
        conta.setTitular(null);
        conta.setNumeroConta("");
        System.out.println("-------------------------------------------------");

        // 4. Chame os métodos depositar() e sacar()

        System.out.println("-> Testes de Depósito e Saque (Saldo Inicial: R$" + String.format("%.2f", conta.getSaldo()) + ")");
        
        // Depósito com sucesso
        conta.depositar(200.00); 
        
        // Tentativa de depósito inválida (valor negativo)
        conta.depositar(-50.00); 

        // Saque com sucesso
        conta.sacar(75.50); 

        // Tentativa de saque inválida (valor negativo)
        conta.sacar(-10.00); 

        // Tentativa de saque inválida (saldo insuficiente)
        conta.sacar(500.00); 
        
        System.out.println("-------------------------------------------------");

        // 5. Use o Getter para imprimir o saldo final
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Número da Conta: " + conta.getNumeroConta());
        System.out.println("Saldo Final (via getSaldo()): R$" + String.format("%.2f", conta.getSaldo()));

    }
}