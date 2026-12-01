
public class Principal {

    public static void main(String[] args) {

        Cabecalho cabecalho = new Cabecalho();
        cabecalho.exibirCabecalho();

        System.out.println("Bem-vindo ao Quiz de Jiu-Jitsu!");
        System.out.println("Teste seus conhecimentos na Arte Suave!");
        System.out.println();

        Questao[] questoes = new Questao[15];

        // QUESTAO 1
        questoes[0] = new Questao();
        questoes[0].pergunta = "1) Qual país é considerado a origem do Jiu-Jitsu moderno?";
        questoes[0].opcaoA = "A) Brasil";
        questoes[0].opcaoB = "B) Japão";
        questoes[0].opcaoC = "C) China";
        questoes[0].opcaoD = "D) Coreia do Sul";
        questoes[0].opcaoE = "E) Tailândia";
        questoes[0].correta = "B";

        // QUESTAO 2
        questoes[1] = new Questao();
        questoes[1].pergunta = "2) Qual família teve grande importância no desenvolvimento do Jiu-Jitsu brasileiro?";
        questoes[1].opcaoA = "A) Família Silva";
        questoes[1].opcaoB = "B) Família Oliveira";
        questoes[1].opcaoC = "C) Família Gracie";
        questoes[1].opcaoD = "D) Família Santos";
        questoes[1].opcaoE = "E) Família Pereira";
        questoes[1].correta = "C";

        // QUESTAO 3
        questoes[2] = new Questao();
        questoes[2].pergunta = "3) Qual é o principal objetivo do Jiu-Jitsu?";
        questoes[2].opcaoA = "A) Derrubar o adversário apenas";
        questoes[2].opcaoB = "B) Aplicar golpes de soco";
        questoes[2].opcaoC = "C) Vencer por nocaute";
        questoes[2].opcaoD = "D) Controlar e finalizar o adversário";
        questoes[2].opcaoE = "E) Utilizar chutes";
        questoes[2].correta = "D";

        // QUESTAO 4
        questoes[3] = new Questao();
        questoes[3].pergunta = "4) Qual é a faixa que representa o início da graduação adulta no Jiu-Jitsu?";
        questoes[3].opcaoA = "A) Branca";
        questoes[3].opcaoB = "B) Azul";
        questoes[3].opcaoC = "C) Roxa";
        questoes[3].opcaoD = "D) Marrom";
        questoes[3].opcaoE = "E) Preta";
        questoes[3].correta = "A";

        // QUESTAO 5
        questoes[4] = new Questao();
        questoes[4].pergunta = "5) Qual técnica é utilizada para forçar o adversário a desistir através de um estrangulamento?";
        questoes[4].opcaoA = "A) Raspagem";
        questoes[4].opcaoB = "B) Passagem de guarda";
        questoes[4].opcaoC = "C) Estrangulamento";
        questoes[4].opcaoD = "D) Queda";
        questoes[4].opcaoE = "E) Montada";
        questoes[4].correta = "C";

        // QUESTAO 6
        questoes[5] = new Questao();
        questoes[5].pergunta = "6) O que significa fazer uma raspagem no Jiu-Jitsu?";
        questoes[5].opcaoA = "A) Aplicar um estrangulamento";
        questoes[5].opcaoB = "B) Inverter a posição, saindo de baixo para cima";
        questoes[5].opcaoC = "C) Derrubar o adversário em pé";
        questoes[5].opcaoD = "D) Imobilizar o braço";
        questoes[5].opcaoE = "E) Fugir da luta";
        questoes[5].correta = "B";

        // QUESTAO 7
        questoes[6] = new Questao();
        questoes[6].pergunta = "7) Qual é o nome da posição em que o lutador fica sobre o tronco do adversário, controlando-o?";
        questoes[6].opcaoA = "A) Guarda fechada";
        questoes[6].opcaoB = "B) Cem quilos";
        questoes[6].opcaoC = "C) Meia-guarda";
        questoes[6].opcaoD = "D) Montada";
        questoes[6].opcaoE = "E) De quatro";
        questoes[6].correta = "D";

        // QUESTAO 8
        questoes[7] = new Questao();
        questoes[7].pergunta = "8) O que é uma passagem de guarda?";
        questoes[7].opcaoA = "A) Sair da luta";
        questoes[7].opcaoB = "B) Aplicar uma queda";
        questoes[7].opcaoC = "C) Superar as pernas do adversário e chegar a uma posição de controle";
        questoes[7].opcaoD = "D) Fazer uma defesa de estrangulamento";
        questoes[7].opcaoE = "E) Aplicar uma chave de pé";
        questoes[7].correta = "C";

        // QUESTAO 9
        questoes[8] = new Questao();
        questoes[8].pergunta = "9) Qual é a finalidade de bater três vezes no adversário ou no tatame durante uma luta?";
        questoes[8].opcaoA = "A) Pedir para continuar";
        questoes[8].opcaoB = "B) Indicar desistência";
        questoes[8].opcaoC = "C) Pedir uma pausa";
        questoes[8].opcaoD = "D) Solicitar pontuação";
        questoes[8].opcaoE = "E) Comemorar";
        questoes[8].correta = "B";

        // QUESTAO 10
        questoes[9] = new Questao();
        questoes[9].pergunta = "10) Qual destas posições normalmente vale 4 pontos em competições de Jiu-Jitsu?";
        questoes[9].opcaoA = "A) Guarda fechada";
        questoes[9].opcaoB = "B) Meia-guarda";
        questoes[9].opcaoC = "C) Montada";
        questoes[9].opcaoD = "D) Pegada nas costas sem ganchos";
        questoes[9].opcaoE = "E) Defesa de queda";
        questoes[9].correta = "C";

        // QUESTAO 11
        questoes[10] = new Questao();
        questoes[10].pergunta = "11) Qual é o nome do uniforme tradicional utilizado no Jiu-Jitsu com kimono?";
        questoes[10].opcaoA = "A) Dobok";
        questoes[10].opcaoB = "B) Judogi";
        questoes[10].opcaoC = "C) Kimono";
        questoes[10].opcaoD = "D) Rashguard";
        questoes[10].opcaoE = "E) Quimono de karatê";
        questoes[10].correta = "C";

        // QUESTAO 12
        questoes[11] = new Questao();
        questoes[11].pergunta = "12) Qual é a faixa que vem depois da azul na graduação adulta?";
        questoes[11].opcaoA = "A) Branca";
        questoes[11].opcaoB = "B) Preta";
        questoes[11].opcaoC = "C) Marrom";
        questoes[11].opcaoD = "D) Roxa";
        questoes[11].opcaoE = "E) Vermelha";
        questoes[11].correta = "D";

        // QUESTAO 13
        questoes[12] = new Questao();
        questoes[12].pergunta = "13) O que é uma chave de braço conhecida como armbar?";
        questoes[12].opcaoA = "A) Uma técnica de torção do joelho";
        questoes[12].opcaoB = "B) Uma finalização que hiperestende o cotovelo";
        questoes[12].opcaoC = "C) Uma queda de quadril";
        questoes[12].opcaoD = "D) Uma passagem de guarda";
        questoes[12].opcaoE = "E) Um estrangulamento";
        questoes[12].correta = "B";

        // QUESTAO 14
        questoes[13] = new Questao();
        questoes[13].pergunta = "14) Qual é a principal diferença entre as modalidades Gi e No-Gi?";
        questoes[13].opcaoA = "A) No-Gi não possui regras";
        questoes[13].opcaoB = "B) Gi é praticado sem uniforme";
        questoes[13].opcaoC = "C) No-Gi utiliza kimono";
        questoes[13].opcaoD = "D) Gi utiliza kimono e No-Gi utiliza roupas específicas sem kimono";
        questoes[13].opcaoE = "E) Não existe diferença";
        questoes[13].correta = "D";

        // QUESTAO 15
        questoes[14] = new Questao();
        questoes[14].pergunta = "15) Qual é o nome da entidade internacional que organiza regras e campeonatos de Jiu-Jitsu esportivo?";
        questoes[14].opcaoA = "A) FIFA";
        questoes[14].opcaoB = "B) UFC";
        questoes[14].opcaoC = "C) FIBA";
        questoes[14].opcaoD = "D) FIA";
        questoes[14].opcaoE = "E) IBJJF";
        questoes[14].correta = "E";

        // INICIO DO QUIZ
        int acertos = 0;

        for (int i = 0; i < questoes.length; i++) {

            System.out.println("----------------------------------------------");
            System.out.println("QUESTAO " + (i + 1) + " DE " + questoes.length);
            System.out.println("----------------------------------------------");

            questoes[i].escrevaQuestao();

            String resposta = questoes[i].leiaResposta();

            if (questoes[i].isCorreta(resposta)) {
                acertos++;
            }
        }

        // RESULTADO FINAL
        System.out.println("==============================================");
        System.out.println("              RESULTADO FINAL");
        System.out.println("==============================================");
        System.out.println("Aluno: Gustavo Santos Ribeiro");
        System.out.println("Total de questões: " + questoes.length);
        System.out.println("Respostas corretas: " + acertos);
        System.out.println("Respostas erradas: " + (questoes.length - acertos));
        System.out.println("Pontuação: " + acertos + " de 15");
        System.out.println("Aproveitamento: " + (acertos * 100 / questoes.length) + "%");
        System.out.println("----------------------------------------------");

        if (acertos >= 12) {
            System.out.println("Excelente! Você conhece muito sobre Jiu-Jitsu!");
        } else if (acertos >= 8) {
            System.out.println("Muito bom! Continue evoluindo!");
        } else if (acertos >= 5) {
            System.out.println("Bom esforço! Continue estudando!");
        } else {
            System.out.println("Continue treinando e aprendendo!");
        }

        System.out.println("==============================================");
        System.out.println("Obrigado por participar do Quiz!");
    }
}

