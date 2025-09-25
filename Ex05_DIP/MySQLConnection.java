package Ex05_DIP;

public class MySQLConnection implements Connection{
    @Override
    public void connectar() {
        System.out.println("Conectando com MYSQL");
    }
}
