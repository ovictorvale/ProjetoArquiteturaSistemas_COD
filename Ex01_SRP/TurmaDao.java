package Ex01_SRP;

import java.util.ArrayList;
import java.util.List;

public class TurmaDao {

    public List<Aluno> load(){
        List<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno("Maria", "1"));
        lista.add(new Aluno("Victor", "2"));
        lista.add(new Aluno("Pedro", "3"));
        lista.add(new Aluno("Gabriel", "4"));
        lista.add(new Aluno("Paulo", "5"));
        lista.add(new Aluno("Rodrigo", "6"));

        return lista;
    }

    public void save(Aluno aluno){

    }

    public void update(){

    }

    public void delete(){

    }


}
