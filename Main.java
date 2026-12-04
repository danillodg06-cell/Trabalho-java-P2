import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Quiz de Animes - execução via console.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        exibirCabecalho();

        List<Questao> questoes = criarQuestoes();
        int acertos = 0;

        // Percorre cada questão
        for (int i = 0; i < questoes.size(); i++) {
            Questao q = questoes.get(i);

            System.out.println("Questão " + (i + 1) + " de " + questoes.size());
            System.out.println(q.getEnunciado());

            String[] alternativas = q.getAlternativas();
            char letra = 'A';
            for (String alt : alternativas) {
                System.out.println("  " + letra + ") " + alt);
                letra++;
            }

            int opcao = lerOpcao(scanner);

            if (q.verificarResposta(opcao)) {
                System.out.println(">> Resposta correta!\n");
                acertos++;
            } else {
                char certa = (char) ('A' + q.getRespostaCorreta() - 1);
                System.out.println(">> Resposta errada! A correta era a letra " + certa + ".\n");
            }
        }

        // Resultado final
        double porcentagem = (acertos * 100.0) / questoes.size();
        System.out.println("=======================================");
        System.out.println("RESULTADO FINAL");
        System.out.println("Acertos: " + acertos + " de " + questoes.size());
        System.out.printf("Porcentagem de acertos: %.2f%%%n", porcentagem);
        System.out.println("=======================================");
        System.out.println("Obrigado por participar do Quiz de Animes! Até a próxima, otaku! 🎌");

        scanner.close();
    }

    /** Mostra o cabeçalho do sistema. */
    private static void exibirCabecalho() {
        System.out.println("=======================================");
        System.out.println("         QUIZ DE ANIMES");
        System.out.println("=======================================");
        System.out.println("Aluno: SEU NOME COMPLETO");
        System.out.println("Professor: NOME DO PROFESSOR");
        System.out.println("Faculdade: NOME DA FACULDADE");
        System.out.println("=======================================\n");
    }

    /** Lê a letra digitada (A-D) e converte para número (1-4). Repete até ser válida. */
    private static int lerOpcao(Scanner scanner) {
        while (true) {
            System.out.print("Sua resposta (A, B, C ou D): ");
            String entrada = scanner.nextLine().trim().toUpperCase();

            switch (entrada) {
                case "A":
                    return 1;
                case "B":
                    return 2;
                case "C":
                    return 3;
                case "D":
                    return 4;
                default:
                    System.out.println("Opção inválida! Digite apenas A, B, C ou D.");
            }
        }
    }

    /** Cria a lista com as 15 questões do quiz. */
    private static List<Questao> criarQuestoes() {
        List<Questao> lista = new ArrayList<>();

        lista.add(new Questao("Quem é o protagonista de Naruto?",
                new String[]{"Naruto Uzumaki", "Sasuke Uchiha", "Kakashi Hatake", "Rock Lee"}, 1));

        lista.add(new Questao("Qual é o sonho de Monkey D. Luffy em One Piece?",
                new String[]{"Ser o melhor espadachim", "Ser o Rei dos Piratas", "Encontrar All Blue", "Desenhar o mapa do mundo"}, 2));

        lista.add(new Questao("Qual é a raça de Goku em Dragon Ball?",
                new String[]{"Namekuseijin", "Humano", "Saiyajin", "Majin"}, 3));

        lista.add(new Questao("Qual é o nome do protagonista de Attack on Titan?",
                new String[]{"Armin Arlert", "Levi Ackerman", "Mikasa Ackerman", "Eren Yeager"}, 4));

        lista.add(new Questao("Em Death Note, qual objeto dá a Light Yagami o poder de matar?",
                new String[]{"Um caderno", "Uma espada", "Um anel", "Um relógio"}, 1));

        lista.add(new Questao("Quem são os irmãos protagonistas de Fullmetal Alchemist?",
                new String[]{"Roy e Riza Mustang", "Edward e Alphonse Elric", "Sanji e Zoro", "Naruto e Sasuke"}, 2));

        lista.add(new Questao("Em Demon Slayer, qual é o nome da irmã de Tanjiro que virou demônio?",
                new String[]{"Shinobu", "Mitsuri", "Nezuko", "Kanao"}, 3));

        lista.add(new Questao("Quem dirigiu o filme \"A Viagem de Chihiro\"?",
                new String[]{"Makoto Shinkai", "Satoshi Kon", "Mamoru Hosoda", "Hayao Miyazaki"}, 4));

        lista.add(new Questao("Qual é o Pokémon inseparável de Ash Ketchum?",
                new String[]{"Pikachu", "Charmander", "Squirtle", "Bulbasaur"}, 1));

        lista.add(new Questao("Qual é o nome do protagonista de My Hero Academia?",
                new String[]{"Katsuki Bakugo", "Izuku Midoriya", "Shoto Todoroki", "Tenya Iida"}, 2));

        lista.add(new Questao("Quem é a protagonista de Sailor Moon?",
                new String[]{"Ami Mizuno", "Rei Hino", "Usagi Tsukino", "Minako Aino"}, 3));

        lista.add(new Questao("Em Bleach, Ichigo Kurosaki se torna o quê?",
                new String[]{"Quincy", "Hollow", "Arrancar", "Shinigami Substituto"}, 4));

        lista.add(new Questao("Em Hunter x Hunter, quem é o melhor amigo de Gon Freecss?",
                new String[]{"Killua Zoldyck", "Kurapika", "Leorio", "Hisoka"}, 1));

        lista.add(new Questao("Em Jujutsu Kaisen, quem é o hospedeiro de Ryomen Sukuna?",
                new String[]{"Megumi Fushiguro", "Yuji Itadori", "Satoru Gojo", "Nobara Kugisaki"}, 2));

        lista.add(new Questao("Qual é o nome da raposa de nove caudas selada em Naruto?",
                new String[]{"Shukaku", "Matatabi", "Kurama", "Gyuki"}, 3));

        return lista;
    }
}
