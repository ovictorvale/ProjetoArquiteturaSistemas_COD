package Ex05_DIP;

public class LembraSenha {

    private Connection dbConn;

    public LembraSenha(Connection conn){
        this.dbConn = conn;
    }

    public void connectar(){
        this.dbConn.connectar();
    }
}
