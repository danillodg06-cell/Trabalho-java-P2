/**
 * Representa uma questão do Quiz: enunciado, alternativas e resposta correta.
 */
public class Questao {

    private String enunciado;
    private String[] alternativas;
    private int respostaCorreta; // posição da alternativa correta (1 a 4)

    public Questao(String enunciado, String[] alternativas, int respostaCorreta) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getAlternativas() {
        return alternativas;
    }

    public int getRespostaCorreta() {
        return respostaCorreta;
    }

    /** Verifica se a opção escolhida (1 a 4) é a correta. */
    public boolean verificarResposta(int opcao) {
        return opcao == respostaCorreta;
    }
}
