package Ex01_SRP;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Turma turma = new Turma();
        turma.imprimeListaChamada();
        turma.add(new Aluno("Ronnisson", "1"));
        turma.imprimeListaChamada();
        System.out.println(turma.getTotalAunos());

    }
}