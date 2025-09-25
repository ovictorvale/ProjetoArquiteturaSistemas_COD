package Atv_Proposta_SIGLETON;

public class Test2 {

    public void escreveDb(){
        Db_conn db =Db_conn.getInstance();
        db.println("db 02");
    }


}
