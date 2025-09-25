package Ex02_OCP;

public class Main {
    public static void main(String[] args) {

        Contrato c1 = new Contrato(1250);
        Pagamento c2 = new Contrato(1250);

        Estagio e1 = new Estagio(900.5f);
        Pagamento e2 = new Estagio(950.5f);

        Pagamento clt1 = new CLT(1600f);

        float folhaPagamento;

        Folha f1 = new Folha();
        f1.add(c1);
        f1.add(c2);
        f1.add(e1);
        f1.add(e2);
        f1.add(clt1);


        folhaPagamento = f1.calcular();
        System.out.println(folhaPagamento);
//
//        folhaPagamento = f1.calcular(c2);
//        System.out.println(folhaPagamento);


    }
}
