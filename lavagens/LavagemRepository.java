package lavagens;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class LavagemRepository {

    private static final String CAMINHO_ARQUIVO = "lavagens.txt";

    public void registrarLavagem(String codigoItem) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO, true))) {
            bw.write(codigoItem + " - " + LocalDate.now().toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int contarLavagens(String codigoItem) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.startsWith(codigoItem + " - ")) {
                    count++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return count;
    }
    
    public void exibirLavagens() {
        try (BufferedReader br = new BufferedReader(new FileReader(CAMINHO_ARQUIVO))) {
            String linha;
            System.out.println("\n=== Registro de Lavagens ===");
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
            System.out.println("============================\n");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de lavagens não encontrado.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
