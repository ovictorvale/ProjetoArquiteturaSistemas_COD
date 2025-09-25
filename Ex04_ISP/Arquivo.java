package Ex04_ISP;

public class Arquivo implements PercistenciaARQ{

    @Override
    public void append() {
        System.out.println("Adicionar um elemento.");
    }

    @Override
    public void next() {
        System.out.println("Ir para próximo elemento");
    }

    @Override
    public void previous() {
        System.out.println("Ir para o elemento anterior.");
    }

    @Override
    public void read() {
        System.out.println("Ler o elemento.");
    }

    @Override
    public void write() {
        System.out.println("Escreve em um elemento.");
    }
}
