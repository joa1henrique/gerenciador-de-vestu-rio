package itensPrincipal;

import itensPrincipal.RepositorioItemTxt;
import looks.Look;
import looks.LookRepository;
import emprestimos.EmprestimoRepository;
import lavagens.LavagemRepository;

import java.util.List;
import java.util.Scanner;

@SuppressWarnings("unused")
public class Menu {

    private Scanner scanner = new Scanner(System.in);
    private RepositorioItemTxt repoItens = new RepositorioItemTxt();
    private LookRepository repoLooks = new LookRepository();
    private EmprestimoRepository repoEmprestimos = new EmprestimoRepository();
    private LavagemRepository repoLavagens = new LavagemRepository();

    public void exibirMenu() {
        int opcao;

        do {
            exibirOpcoes();

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
            case 1:
                repoItens.listarItens();
                aguardarMostrarMenu();
                break;
            case 2:
                adicionarItem();
                aguardarMostrarMenu();
                break;
            case 3:
                removerItem();
                aguardarMostrarMenu();
                break;
            case 4:
                registrarUsoItem();
                aguardarMostrarMenu();
                break;
            case 5:
                repoLooks.exibirLooks();
                aguardarMostrarMenu();
                break;
            case 6:
                criarLook();
                aguardarMostrarMenu();
                break;
            case 7:
                removerLook();
                aguardarMostrarMenu();
                break;
            case 8:
                registrarUsoLook();
                aguardarMostrarMenu();
                break;
            case 9:
                registrarEmprestimo();
                aguardarMostrarMenu();
                break;
            case 10:
                registrarDevolucao();
                aguardarMostrarMenu();
                break;
            case 11:
                exibirEmprestimos();
                aguardarMostrarMenu();
                break;
            case 12:
                registrarLavagem();
                aguardarMostrarMenu();
                break;
            case 13:
                exibirLavagens();
                aguardarMostrarMenu();
                break;
            case 14:
                exibirEstatisticas();
                aguardarMostrarMenu();
                break;
            case 15:
                limparTerminal();
                aguardarMostrarMenu();
                break;
            case 0:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Esse comando não existe.");
                aguardarMostrarMenu();
        }
            
        } while (opcao != 0);
    }


    private void exibirOpcoes() {
        System.out.println("\n==== MENU ====");
        System.out.println("1 - Listar Itens");
        System.out.println("2 - Adicionar Item");
        System.out.println("3 - Remover Item");
        System.out.println("4 - Registrar Uso de Item");
        System.out.println("5 - Listar Looks");
        System.out.println("6 - Criar Look");
        System.out.println("7 - Remover Look");
        System.out.println("8 - Registrar Uso de Look");
        System.out.println("9 - Registrar Empréstimo");
        System.out.println("10 - Registrar Devolução");
        System.out.println("11 - Exibir Emprestimos");
        System.out.println("12 - Registrar Lavagem");
        System.out.println("13 - Exibir Lavagens");
        System.out.println("14 - Estatísticas");
        System.out.println("15 - Limpar Tela");
        System.out.println("0 - Sair");
    }


    private void aguardarMostrarMenu() {
        System.out.print("\nDigite 'm' para voltar ao menu: ");
        while (!scanner.nextLine().equalsIgnoreCase("m")) {
            System.out.print("Digite 'm' para voltar ao menu: ");
        }
        limparTerminal();
    }

    private void limparTerminal() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    private void adicionarItem() {
        System.out.println("Digite o tipo de item (bone(1), chapeu(2), blusa(3), camisa(4), vestido(5), bermuda(6), shorts(7), calca(8),\n salto(9), sandalia(10), sapato(11), tenis(12), cueca(13), calcinha(14), anel(15), brinco(16),\n colar(17), oculos(18), pulseira(19), relogio(20), casaco(21), jaqueta(22).):");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite o código do item: ");
        String codigo = scanner.nextLine();

        System.out.print("Digite o nome do item: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a cor do item: ");
        String cor = scanner.nextLine();

        System.out.print("Digite a loja de origem do item: ");
        String loja = scanner.nextLine();

        System.out.print("Digite o tamanho do item (ex.: P(1), M(2), G(3)): ");
        int tamanho = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite o estado de conservação (Novo(1), Usado(2), Desgastado(3)): ");
        int estado = scanner.nextInt();
        scanner.nextLine();

        repoItens.inserirItem(tipo, nome, codigo, cor, loja, tamanho, estado);
        System.out.println("Item adicionado com sucesso!");
    }

    private void removerItem() {
        System.out.print("Digite o código do item que deseja remover: ");
        String codigo = scanner.nextLine();
        repoItens.removerItem(codigo);
        System.out.println("Item removido (se existia).");
    }

    private void criarLook() {
        System.out.print("Digite o código do novo Look: ");
        String codigoLook = scanner.nextLine();
        Look novoLook = new Look(codigoLook);

        String resposta;
        do {
            System.out.print("Digite o código do item para adicionar ao Look: ");
            String codigoItem = scanner.nextLine();
            try {
                novoLook.adicionarItem(codigoItem);
            } catch (Exception e) {
                System.out.println("Erro ao adicionar item: " + e.getMessage());
            }

            System.out.print("Deseja adicionar outro item? (s/n): ");
            resposta = scanner.nextLine().trim().toLowerCase();

        } while (resposta.equals("s"));

        repoLooks.adicionarLook(novoLook);
        System.out.println("Look criado com sucesso!");
    }

    private void removerLook() {
        System.out.print("Digite o código do Look que deseja remover: ");
        String codigo = scanner.nextLine();
        repoLooks.removerLook(codigo);
    }

    private void registrarUsoItem() {
        System.out.print("Digite o código do item para registrar o uso: ");
        String codigo = scanner.nextLine();
        repoItens.registrarUso(codigo);
        System.out.println("Uso registrado para o item " + codigo);
    }

    private void registrarUsoLook() {
        System.out.print("Digite o código do look para registrar o uso: ");
        String codigo = scanner.nextLine();
        repoLooks.registrarUsoLook(codigo);
        System.out.println("Uso registrado para o look " + codigo);
    }

    private void registrarEmprestimo() {
        System.out.print("Digite o código do item para registrar empréstimo: ");
        String codigo = scanner.nextLine();
        repoEmprestimos.registrarEmprestimo(codigo);
        System.out.println("Empréstimo registrado para o item " + codigo);
    }

    private void registrarDevolucao() {
        System.out.print("Digite o código do item para registrar devolução: ");
        String codigo = scanner.nextLine();
        repoEmprestimos.registrarDevolucao(codigo);
        System.out.println("Devolução registrada para o item " + codigo);
    }
    
    private void exibirEmprestimos() {
        System.out.println("\n=== Registro de Emprestimos ===");
        repoEmprestimos.exibirEmprestimos();
    }

    private void registrarLavagem() {
        System.out.print("Digite o código do item para registrar lavagem: ");
        String codigo = scanner.nextLine();
        repoLavagens.registrarLavagem(codigo);
        System.out.println("Lavagem registrada para o item " + codigo);
    }

    private void exibirLavagens() {
        System.out.println("\n=== Registro de Lavagens ===");
        repoLavagens.exibirLavagens();
    }

    private void exibirEstatisticas() {
        System.out.println("\n=== Estatísticas ===");
        System.out.println("1 - Consultar usos de um item");
        System.out.println("2 - Ver dias desde empréstimo de um item");
        System.out.println("3 - Contar lavagens de um item");
        System.out.println("4 - Exibir 5 itens mais usados");
        System.out.println("5 - Exibir 5 itens menos usados");
        System.out.println("6 - Exibir 5 looks mais usados");
        System.out.println("0 - Voltar");

        int escolha = -1;
        while (escolha != 0) {
            System.out.print("Escolha uma opção: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                continue;
            }

            switch (escolha) {
                case 1:
                    System.out.print("Digite o código do item: ");
                    String codigoUso = scanner.nextLine();
                    int usos = repoItens.consultarUsos(codigoUso);
                    System.out.println("O item " + codigoUso + " foi usado " + usos + " vezes.");
                    break;

                case 2:
                    System.out.print("Digite o código do item: ");
                    String codigoEmprestimo = scanner.nextLine();
                    int dias = repoEmprestimos.quantidadeDeDiasDesdeEmprestimo(codigoEmprestimo);
                    if (dias == -1) {
                        System.out.println("O item " + codigoEmprestimo + " não está emprestado.");
                    } else {
                        System.out.println("O item " + codigoEmprestimo + " está emprestado há " + dias + " dias.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o código do item: ");
                    String codigoLavagem = scanner.nextLine();
                    int lavagens = repoLavagens.contarLavagens(codigoLavagem);
                    System.out.println("O item " + codigoLavagem + " foi lavado " + lavagens + " vezes.");
                    break;

                case 4:
                    repoItens.exibirTop5ItensMaisUsados();
                    break;

                case 5:
                    repoItens.exibirTop5ItensMenosUsados();
                    break;

                case 6:
                    repoLooks.exibirTop5LooksMaisUsados();
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
