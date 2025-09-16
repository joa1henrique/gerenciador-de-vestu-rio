package emprestimos;

import java.io.*;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class EmprestimoRepository {

    private static final String CAMINHO_ARQUIVO = "emprestimos.txt";

    public void registrarEmprestimo(String codigoItem) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO, true))) {
            bw.write(codigoItem + " - " + LocalDate.now().toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void registrarDevolucao(String codigoItem) {
        List<String> linhas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.startsWith(codigoItem + " - ")) {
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int quantidadeDeDiasDesdeEmprestimo(String codigoItem) {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigoItem + " - ")) {
                    String[] partes = linha.split(" - ");
                    LocalDate dataEmprestimo = LocalDate.parse(partes[1]);
                    return (int) ChronoUnit.DAYS.between(dataEmprestimo, LocalDate.now());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1; //negativo sinaliza que o item não está emprestado
    }
    
    public void exibirEmprestimos() {
        System.out.println("\n=== Registro de Empréstimos ===");
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            boolean vazio = true;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
                vazio = false;
            }
            if (vazio) {
                System.out.println("Nenhum empréstimo registrado.");
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo de empréstimos: " + e.getMessage());
        }
    }
}
