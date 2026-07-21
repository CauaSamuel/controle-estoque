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
        } else if (valor <= 0) {
            System.out.println("Valor Inválido");
        } else {
            saldo = saldo - valor;
        }
    }

    public void credito(int valor){
        if (valor <= 0){
            System.out.println("Valor Inválido");
        } else {
            saldo += valor;
        }
    }

    public void transferencia(Estoque destino, int valorTransferencia){
        if (valorTransferencia > this.getSaldo()){
            System.out.println("Saldo insuficiente para realizar a transferência");
        } else {
            this.debito(valorTransferencia);
            destino.credito(valorTransferencia);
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
