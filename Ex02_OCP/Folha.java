package Ex02_OCP;

import java.util.ArrayList;
import java.util.List;

public class Folha {

    private float saldo;
    private List<Pagamento> listaPagamento;

    public Folha() {
        this.saldo = 0f;
        this.listaPagamento = new ArrayList<Pagamento>();
    }

    public void add(Pagamento pague){
        this.listaPagamento.add(pague);
    }

    public float calcular (){
       for(Pagamento p : listaPagamento){
           this.saldo += p.getSaldo();
       }
        return this.saldo;
    }
}
