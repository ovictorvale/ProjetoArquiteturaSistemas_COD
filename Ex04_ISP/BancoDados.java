package Ex04_ISP;

public class BancoDados implements PercistenciaBD{

    public void save(){
        System.out.println("Salvando em banco de dados.");
    }

    public void insert(){
        System.out.println("Inserindo em banco de dados");
    }

    public void delete(){
        System.out.println("Deletando em banco de dados.");
    }
}
