public class ContaBancaria {

    // 🔑 Atributos privados (Encapsulamento)
    private String numeroConta;
    private String titular;
    private double saldo; // Inicializado por padrão com 0.0

    // Construtor opcional para facilitar a inicialização
    public ContaBancaria() {
        this.saldo = 0.0;
    }

    // --- Getters (Acesso) ---

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    // O saldo é somente leitura, a modificação é feita apenas via depositar/sacar
    public double getSaldo() {
        return saldo;
    }

    // --- Setters (Modificação com Validação) ---

    public void setNumeroConta(String numeroConta) {
        // Validação: Não pode ser nulo ou vazio
        if (numeroConta != null && !numeroConta.trim().isEmpty()) {
            this.numeroConta = numeroConta;
        } else {
            System.err.println("Erro: Número da conta não pode ser nulo ou vazio.");
        }
    }

    public void setTitular(String titular) {
        // Validação: Não pode ser nulo ou vazio
        if (titular != null && !titular.trim().isEmpty()) {
            this.titular = titular;
        } else {
            System.err.println("Erro: Titular não pode ser nulo ou vazio.");
        }
    }

    // Não há setSaldo() - O saldo é modificado apenas pelos métodos de transação
    // --------------------------------------------------------------------------

    // --- 3. Métodos de Transação (Lógica de Negócio) ---

    /**
     * Adiciona um valor ao saldo se for positivo.
     */
    public void depositar(double valor) {
        // Validação: O valor deve ser positivo
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("✅ Depósito de R$" + String.format("%.2f", valor) + " realizado com sucesso.");
            System.out.println("Saldo atual: R$" + String.format("%.2f", this.saldo));
        } else {
            System.err.println("❌ Erro no depósito: O valor deve ser positivo.");
        }
    }

    /**
     * Subtrai um valor do saldo se for positivo e houver saldo suficiente.
     */
    public void sacar(double valor) {
        // Validação 1: O valor deve ser positivo
        if (valor <= 0) {
            System.err.println("❌ Erro no saque: O valor deve ser positivo.");
            return;
        }

        // Validação 2: Saldo suficiente
        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("✅ Saque de R$" + String.format("%.2f", valor) + " realizado com sucesso.");
            System.out.println("Saldo atual: R$" + String.format("%.2f", this.saldo));
        } else {
            System.err.println("❌ Erro no saque: Saldo insuficiente. Saldo atual: R$" + String.format("%.2f", this.saldo) + ".");
        }
    }
}