package Ex01_SRP;

import java.util.List;

public class TurmaView {

//    Método que manda para a tela as informações
    public void mostraDados(){

    }


//      Método destinado a impressão das informações no terminal
    public void imprimeDados(List<Aluno> listaTurma){
        for (Aluno a1 : listaTurma){
            System.out.println(a1.getNome() + " - " + a1.getMatricula() + " - " + "\t\t[  ]");
        }

    }

}
