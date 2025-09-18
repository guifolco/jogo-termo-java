import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BancoDePalavras {
    
    private List<String> palavras;
    private Random geradorAleatorio;

    public BancoDePalavras() {
        this.palavras = new ArrayList<>();
        this.geradorAleatorio = new Random();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("palavras.txt"))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                this.palavras.add(linha.trim().toLowerCase());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Erro: O arquivo 'palavras.txt' não foi encontrado na raiz do projeto.");
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo de palavras: " + e.getMessage());
        }
    }

    public String sortearPalavra() {
        if (palavras.isEmpty()) {
            return "termo";
        }
        int indiceAleatorio = geradorAleatorio.nextInt(palavras.size());
        return palavras.get(indiceAleatorio);
    }
}