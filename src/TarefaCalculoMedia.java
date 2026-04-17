public class TarefaCalculoMedia {


    public static void main(String args[]) {
        calculoMedia();
    }

    public static void calculoMedia() {
        int aluno1 = 7;
        int aluno2 = 4;
        int aluno3 = 10;
        int aluno4 = 8;

        int media = ((aluno1 + aluno2 + aluno3 + aluno4) / 4);
        System.out.println("A média da turma foi: " + media);
    }
}
