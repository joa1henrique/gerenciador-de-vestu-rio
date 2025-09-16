package itensPrincipal;

import java.io.*;
import java.util.*;
import enums.*;
import itemDaCabeca.*;
import itemDasPernas.*;
import itemCalcado.*;
import itemDeRoupaIntima.*;
import itemDoTronco.*;
import itemDeAcessorio.*;
import itemDeCobertura.*;

public class RepositorioItemTxt {

    private static final String CAMINHO_ARQUIVO = "itens.txt";

    public void inserirItem(int tipo, String nome, String codigo, String cor, String loja, int tamanho, int estado) {
        if (codigoJaExiste(codigo)) {
            System.out.println("Erro: já existe um item com o código '" + codigo + "'.");
            return;
        }

        ItemAbstrato item = criarItemPorTipo(tipo, nome, codigo, cor, loja, tamanho, estado);
        if (item == null) {
            System.out.println("Tipo de item inválido.");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO, true))) {
            bw.write(formatarItem(item) + " - " + tipo + " - usos: 0");
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public ItemAbstrato buscarPorCodigo(String codigo) {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigo + " - ")) {
                    String[] partes = linha.split(" - ");
                    if (partes.length < 7) continue; //ignora linhas com menos de 7 partes depois do split, para evitar erro

                    String nome = partes[1];
                    String cor = partes[2];
                    String loja = partes[3];
                    int tamanho = EnumTamanho.valueOf(partes[4]).getCodigo();
                    int estado = EnumEstadoDeConservacao.valueOf(partes[5]).getCodigo();
                    int tipo;
                    if (partes.length == 8) {
                        tipo = Integer.parseInt(partes[6].trim()); //checa se a formatacao da linha esta certa, senao atribui 0 para a variavel
                    } else {
                        tipo = 0; 
                    }

                    return criarItemPorTipo(tipo, nome, codigo, cor, loja, tamanho, estado);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    public void registrarUso(String codigo) {
        List<String> linhas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigo + " - ")) {
                    String[] partes = linha.split(" - usos: ");
                    int usosAtuais = partes.length == 2 ? Integer.parseInt(partes[1].trim()) : 0;
                    usosAtuais++;
                    linha = partes[0] + " - usos: " + usosAtuais;
                }
                linhas.add(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            for (String l : linhas) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int consultarUsos(String codigo) {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigo + " - ")) {
                    String[] partes = linha.split(" - usos: ");
                    if (partes.length == 2) {
                        return Integer.parseInt(partes[1].trim());
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public void listarItens() {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            System.out.println("\n=== Lista de Itens ===");
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
            System.out.println("======================\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void removerItem(String codigo) {
        List<String> linhas = new ArrayList<>();
        boolean achou = false;
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.startsWith(codigo + " - ")) {
                    linhas.add(linha);
                } else {
                    achou = true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        if (!achou) {
            System.out.println("Item com código " + codigo + " não encontrado.");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            for (String l : linhas) {
                bw.write(l);
                bw.newLine();
            }
            System.out.println("Item removido com sucesso.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean codigoJaExiste(String codigo) {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigo + " - ")) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    private ItemAbstrato criarItemPorTipo(int tipo, String nome, String codigo, String cor, String loja, int tamanho, int estado) {
        switch (tipo) {
            case 1: return new Bone(nome, codigo, cor, loja, tamanho, estado);
            case 2: return new Chapeu(nome, codigo, cor, loja, tamanho, estado);
            case 3: return new Blusa(nome, codigo, cor, loja, tamanho, estado);
            case 4: return new Camisa(nome, codigo, cor, loja, tamanho, estado);
            case 5: return new Vestido(nome, codigo, cor, loja, tamanho, estado);
            case 6: return new Bermuda(nome, codigo, cor, loja, tamanho, estado);
            case 7: return new Shorts(nome, codigo, cor, loja, tamanho, estado);
            case 8: return new Calca(nome, codigo, cor, loja, tamanho, estado);
            case 9: return new Salto(nome, codigo, cor, loja, tamanho, estado);
            case 10: return new Sandalia(nome, codigo, cor, loja, tamanho, estado);
            case 11: return new Sapato(nome, codigo, cor, loja, tamanho, estado);
            case 12: return new Tenis(nome, codigo, cor, loja, tamanho, estado);
            case 13: return new Cueca(nome, codigo, cor, loja, tamanho, estado);
            case 14: return new Calcinha(nome, codigo, cor, loja, tamanho, estado);
            case 15: return new Anel(nome, codigo, cor, loja, tamanho, estado);
            case 16: return new Brinco(nome, codigo, cor, loja, tamanho, estado);
            case 17: return new Colar(nome, codigo, cor, loja, tamanho, estado);
            case 18: return new Oculos(nome, codigo, cor, loja, tamanho, estado);
            case 19: return new Pulseira(nome, codigo, cor, loja, tamanho, estado);
            case 20: return new Relogio(nome, codigo, cor, loja, tamanho, estado);
            case 21: return new Casaco(nome, codigo, cor, loja, tamanho, estado);
            case 22: return new Jaqueta(nome, codigo, cor, loja, tamanho, estado);
            default: return null;
        }
    }

    private String formatarItem(ItemAbstrato item) {
        return item.getCodigoItem() + " - " + item.getNomeItem() + " - " + item.getCor() + " - " + item.getLojaDeOrigem() + " - "
                + item.getTamanho().name() + " - " + item.getEstadoDeConservacao().name();
    }
    
    public void exibirTop5ItensMaisUsados() {
        List<String> linhas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linhas.add(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        linhas.sort((a, b) -> {
            int usosA = extrairUsos(a);
            int usosB = extrairUsos(b);
            return Integer.compare(usosB, usosA);
        });

        System.out.println("\n=== Top 5 Itens com Mais Usos ===");
        int limite = Math.min(5, linhas.size());
        for (int i = 0; i < limite; i++) {
            System.out.println(linhas.get(i));
        }
        System.out.println("==============================\n");
    }

    private int extrairUsos(String linha) {
        String[] partes = linha.split(" - usos: ");
        if (partes.length == 2) {
            try {
                return Integer.parseInt(partes[1].trim());
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        return 0;
    }
    
    public void exibirTop5ItensMenosUsados() {
        List<String> linhas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linhas.add(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        linhas.sort((a, b) -> {
            int usosA = extrairUsos(a);
            int usosB = extrairUsos(b);
            return Integer.compare(usosA, usosB);
        });

        System.out.println("\n=== Top 5 Itens com Menos Usos ===");
        int limite = Math.min(5, linhas.size());
        for (int i = 0; i < limite; i++) {
            System.out.println(linhas.get(i));
        }
        System.out.println("==============================\n");
    }
}
