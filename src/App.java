import java.util.Scanner;

public class App {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BancoDePalavras banco = new BancoDePalavras();

        while (true) {
            JogoTermo partida = new JogoTermo(banco);
            System.out.println("\n--- NOVO JOGO TERMO ---");
            System.out.println("Adivinhe a palavra de 5 letras em 6 tentativas.");
            // System.out.println("(Para Teste) A palavra secreta é: " + partida.getPalavraSecreta());
            // Comentário acima usado para testes, remover ou comentar para testar o jogo.


            while (!partida.isJogoAcabado()) {
                System.out.print("\nDigite seu palpite: ");
                String palpite = scanner.nextLine().toLowerCase();

                if (palpite.length() != 5) {
                    System.out.println("Erro: O palpite deve ter 5 letras.");
                    continue;
                }

                String feedback = partida.verificarPalpite(palpite);
                
                System.out.println("Dica:     " + feedback);
                System.out.println("Palpite:  " + palpite.toUpperCase());
            }

            if (partida.isVitoria()) {
                System.out.println("\nParabéns! Você acertou a palavra!");
            } else {
                System.out.println("\nQue pena! Você não conseguiu. A palavra correta era: " + partida.getPalavraSecreta().toUpperCase());
            }

            System.out.print("\nDeseja jogar novamente? (s/n): ");
            String resposta = scanner.nextLine().toLowerCase();
            if (!resposta.equals("s")) {
                break;
            }
        }

        System.out.println("Obrigado por jogar!");
        scanner.close();
    }
}