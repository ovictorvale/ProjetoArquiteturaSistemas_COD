package Ex01_SRP;

import java.util.List;

public class Turma {

    private List<Aluno> listaTurma;
    private TurmaDao tDao;
    private TurmaView turmaView;

    public Turma() {
        this.tDao = new TurmaDao();
        this.turmaView = new TurmaView();
        listaTurma = tDao.load();
    }

    public void imprimeListaChamada(){
        this.turmaView.imprimeDados(listaTurma);
    }


    public float calcMedia(){
        return 0.0f;
    }

    public List getAluno(){
        return null;
    }

    public int getTotalAunos(){
        int tamanho = this.listaTurma.size();
        return tamanho;
    }

    public void deleteAluno(){

    }

    public void add(Aluno aluno){
        this.listaTurma.add(aluno);
        this.tDao.save(aluno);
    }



}
