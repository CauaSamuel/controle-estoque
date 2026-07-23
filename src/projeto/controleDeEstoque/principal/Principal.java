package projeto.controleDeEstoque.principal;
import projeto.controleDeEstoque.models.Estoque;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estoque estoqueProducao = new Estoque("Estoque Produção", 100);
        Estoque estoqueCentral = new Estoque("Estoque Central", 100);
        String resposta;

        System.out.println("Olá, os saldos atuais em estoque são:");
        estoqueProducao.informaSaldo();
        estoqueCentral.informaSaldo();

        // Roda pelo menos 5 vezes o programa
        for (int i = 0; i < 5; i++) {
            System.out.println("Deseja realizar alguma alteração? SIM / NAO");
            resposta = scanner.nextLine();

            if (resposta.equalsIgnoreCase("SIM")){
                System.out.println("Digite a Alteração Desejada: 1-Crédito / 2-Débito / 3-Transferência");
                int alteracaoDesejada = scanner.nextInt();
                scanner.nextLine(); // consome o ENTER
                int estoqueSelecionado;
                int valorParaAlteracao;

                switch (alteracaoDesejada){
                    // 1 - Crédito
                    case 1:
                        System.out.println("Escolha o Estoque para Alteração: 1-Estoque Produção / 2-Estoque Central");
                        estoqueSelecionado = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        System.out.println("Insira o valor a ser alterado:");
                        valorParaAlteracao = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        if (estoqueSelecionado == 1){
                            // 1-Estoque Produção
                            estoqueProducao.credito(valorParaAlteracao);
                        } else if (estoqueSelecionado == 2) {
                            // 2-Estoque Central
                            estoqueCentral.credito(valorParaAlteracao);
                        } else {
                            System.out.println("Favor inserir uma opção válida.");
                        }
                        break;

                    // 2 - Débito
                    case 2:
                        System.out.println("Escolha o Estoque para Alteração: 1-Estoque Produção / 2-Estoque Central");
                        estoqueSelecionado = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        System.out.println("Insira o valor a ser alterado:");
                        valorParaAlteracao = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        // 1-Estoque Produção
                        if (estoqueSelecionado == 1){
                            estoqueProducao.debito(valorParaAlteracao);
                        } else if (estoqueSelecionado == 2){
                            // 2-Estoque Central
                            estoqueCentral.debito(valorParaAlteracao);
                        } else {
                            System.out.println("Favor inserir uma opção válida.");
                        }
                        break;

                    // 3 - Transferência
                    case 3:
                        System.out.println("Digite o estoque para Débito: 1-Estoque Produção / 2-Estoque Central");
                        int estoqueDebito = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        System.out.println("Digite o estoque para Crédito: 1-Estoque Produção / 2-Estoque Central");
                        int estoqueCredito = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        System.out.println("Qual o valor para transferência?");
                        int valorTransferencia = scanner.nextInt();
                        scanner.nextLine(); // consome o ENTER

                        if (estoqueDebito == 1 && estoqueCredito == 2){
                            // Est Produção para o Est Central
                            estoqueProducao.transferencia(estoqueCentral, valorTransferencia);
                        } else if (estoqueDebito == 2 && estoqueCredito == 1) {
                            // Est Central para o Est Produção
                            estoqueCentral.transferencia(estoqueProducao, valorTransferencia);
                        } else {
                            System.out.println("Opção Inválida. Tente novamente!");
                        }
                        break;

                    default:
                        System.out.println("Favor insira uma opção válida.");
                }
                System.out.println("\nOs saldos atuais em estoque são:");
                estoqueProducao.informaSaldo();
                estoqueCentral.informaSaldo();

            } else if (resposta.equalsIgnoreCase("NAO")){
                System.out.println("Nenhuma alteração realizada.");
                System.out.println("\nOs saldos atuais em estoque são:");
                estoqueProducao.informaSaldo();
                estoqueCentral.informaSaldo();
                break;
            } else {
                System.out.println("Opção Inválida.");
                System.out.println("\nOs saldos atuais em estoque são:");
                estoqueProducao.informaSaldo();
                estoqueCentral.informaSaldo();
                break;
            }
        }
        scanner.close();
    }
}