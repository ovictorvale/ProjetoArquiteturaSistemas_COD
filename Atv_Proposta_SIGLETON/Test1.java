package Atv_Proposta_SIGLETON;

public class Test1 {

    public void escreveDb(){
        Db_conn db =Db_conn.getInstance();
        db.println("db 01");
    }

}
