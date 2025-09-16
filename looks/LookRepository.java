package looks;

import java.io.*;
import java.util.*;

import itensPrincipal.ItemAbstrato;
import itensPrincipal.RepositorioItemTxt;

public class LookRepository {

    private static final String CAMINHO_ARQUIVO = "look.txt";

    public void adicionarLook(Look look) {
        if (codigoJaExiste(look.getCodigoLook())) {
            System.out.println("Erro: já existe um Look com o código '" + look.getCodigoLook() + "'.");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO, true))) {
            bw.write(formatarLinhaLook(look));
            bw.newLine();
            System.out.println("Look adicionado com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void removerLook(String codigo) {
        List<String> linhas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.startsWith(codigo + " - ")) {
                    linhas.add(linha);
                }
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
            System.out.println("Look removido (se existia).\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void exibirLooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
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

    public Look buscarPorCodigo(String codigo) {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigo + " - ")) {
                    int idxUsos = linha.lastIndexOf(" - usos: ");
                    String itensParte;
                    int usos = 0;

                    if (idxUsos != -1) {
                        itensParte = linha.substring(codigo.length() + 3, idxUsos);
                        String usosStr = linha.substring(idxUsos + 8);
                        try {
                            usos = Integer.parseInt(usosStr.trim());
                        } catch (NumberFormatException e) {
                            usos = 0;
                        }
                    } else {
                        itensParte = linha.substring(codigo.length() + 3);
                    }

                    String[] codigosItens = itensParte.split(", ");
                    Look look = new Look(codigo);
                    for (String codigoItem : codigosItens) {
                        if (!codigoItem.isEmpty()) {
                            try {
                                look.adicionarItem(codigoItem);
                            } catch (Exception e) {
                                System.out.println("Erro ao adicionar item " + codigoItem + " no look " + codigo + ": " + e.getMessage());
                            }
                        }
                    }
                    look.setUsos(usos);
                    return look;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void adicionarItemAoLook(String codigoLook, String codigoItem) {
        List<Look> looks = carregarTodosLooks();

        Look lookEncontrado = null;
        for (Look l : looks) {
            if (l.getCodigoLook().equals(codigoLook)) {
                lookEncontrado = l;
                break;
            }
        }

        if (lookEncontrado == null) {
            System.out.println("Look com código " + codigoLook + " não encontrado.");
            return;
        }

        RepositorioItemTxt repoItem = new RepositorioItemTxt();
        ItemAbstrato item = repoItem.buscarPorCodigo(codigoItem);
        if (item == null) {
            System.out.println("Item com código " + codigoItem + " não encontrado.");
            return;
        }

        try {
            lookEncontrado.adicionarItem(item);
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Erro ao adicionar item ao look: " + e.getMessage());
            return;
        }

        salvarTodosLooks(looks);
        System.out.println("Item adicionado ao Look com sucesso!");
    }

    private List<Look> carregarTodosLooks() {
        List<Look> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String codigo = linha.split(" - ")[0];
                if (!codigo.isEmpty()) {
                    Look look = buscarPorCodigo(codigo);
                    if (look != null) lista.add(look);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private void salvarTodosLooks(List<Look> looks) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            for (Look look : looks) {
                bw.write(formatarLinhaLook(look));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void registrarUsoLook(String codigoLook) {
        List<Look> looks = carregarTodosLooks();

        for (Look look : looks) {
            if (look.getCodigoLook().equals(codigoLook)) {
                look.setUsos(look.getUsos() + 1);
                salvarTodosLooks(looks);
                System.out.println("Uso registrado para o look " + codigoLook);
                return;
            }
        }
        System.out.println("Look com código " + codigoLook + " não encontrado.");
    }

    private String formatarLinhaLook(Look look) {
        return look.getCodigoLook() + " - " + look.formatarItensDoLook() + " - usos: " + look.getUsos();
    }
    
    public void exibirTop5LooksMaisUsados() {
        List<Look> looks = carregarTodosLooks();
        looks.sort((l1, l2) -> Integer.compare(l2.getUsos(), l1.getUsos()));

        System.out.println("\n=== Top 5 Looks Mais Usados ===");
        int limite = Math.min(5, looks.size());
        for (int i = 0; i < limite; i++) {
            Look look = looks.get(i);
            System.out.println((i+1) + ". Código: " + look.getCodigoLook() + " - Usos: " + look.getUsos());
        }
        System.out.println("==============================\n");
    }
}
