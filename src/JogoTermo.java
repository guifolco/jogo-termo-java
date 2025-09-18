import java.util.Arrays;

public class JogoTermo {

    private final String palavraSecreta;
    private int tentativasFeitas;
    private boolean vitoria;
    private static final int MAX_TENTATIVAS = 6;

    public JogoTermo(BancoDePalavras banco) {
        this.palavraSecreta = banco.sortearPalavra();
        this.tentativasFeitas = 0;
        this.vitoria = false;
    }

    public String verificarPalpite(String palpite) {
    this.tentativasFeitas++;

    if (palpite.equalsIgnoreCase(this.palavraSecreta)) {
        this.vitoria = true;
        return this.palavraSecreta.toUpperCase();
    }

    char[] gabarito = new char[5];
    Arrays.fill(gabarito, '-');
    boolean[] secretaUsada = new boolean[5];

    for (int i = 0; i < 5; i++) {
        if (palpite.charAt(i) == palavraSecreta.charAt(i)) {
            gabarito[i] = Character.toUpperCase(palpite.charAt(i));
            secretaUsada[i] = true;
        }
    }

    for (int j = 0; j < 5; j++) {
        if (gabarito[j] != '-') {
            continue;
        }
        for (int k = 0; k < 5; k++) {
            if (palpite.charAt(j) == palavraSecreta.charAt(k) && !secretaUsada[k]) {
                gabarito[j] = '+';                 
                secretaUsada[k] = true;
                break;
            }
        }
    }

    return new String(gabarito);
}

    public boolean isVitoria() {
        return this.vitoria;
    }

    public boolean isJogoAcabado() {
        return this.vitoria || this.tentativasFeitas >= MAX_TENTATIVAS;
    }

    public String getPalavraSecreta() {
        return this.palavraSecreta;
    }
}