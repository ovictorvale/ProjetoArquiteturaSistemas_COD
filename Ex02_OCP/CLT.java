package Ex02_OCP;

public class CLT implements Pagamento {

    private float salario;

    public CLT(float salario) {
        this.salario = salario;
    }

    @Override
    public float getSaldo() {
        return this.salario;
    }

    //Atividade de casa: Adicionar mais um classe CLT de forma que siga os conceitos OCP.

}

