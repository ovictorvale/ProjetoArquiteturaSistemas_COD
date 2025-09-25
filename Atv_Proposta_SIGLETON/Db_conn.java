package Atv_Proposta_SIGLETON;

public class Db_conn {

    private static Db_conn instance;
    private Db_conn(){}

    public static Db_conn getInstance() {
        if (instance == null){
            instance = new Db_conn();
        }
        return instance;
    }

    public void println(String msg){
        System.out.println(msg);
    }
}
