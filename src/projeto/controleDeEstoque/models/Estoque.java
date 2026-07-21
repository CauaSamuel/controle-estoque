package projeto.controleDeEstoque.models;

public class Estoque {
    private String nome;
    private int saldo;

    public Estoque(String nome, int saldo) {
        this.nome = nome;
        this.saldo = saldo;
    }

    public void debito(int valor) {
        if (valor > saldo){
            System.out.println("Saldo Insuficiente");
        } else {
            saldo = saldo - valor;
        }
    }

    public void credito(int valor){
        saldo += valor;
    }

    public void transferencia(Estoque estoqueDebito, Estoque estoqueCredito, int valorTransferencia){
        if (valorTransferencia > estoqueDebito.getSaldo()){
            System.out.println("Saldo insuficiente para realizar a transferência");
        } else {
            estoqueDebito.debito(valorTransferencia);
            estoqueCredito.credito(valorTransferencia);
        }
    }

    public void informaSaldo(){
        System.out.println("Saldo Atual de " + this.nome + ": " + this.saldo);
    }

    public int getSaldo() {
        return saldo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
