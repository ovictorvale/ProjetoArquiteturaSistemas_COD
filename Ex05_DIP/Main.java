package Ex05_DIP;

//Módulos de alto nível não devem depemder de módulos de baixo nível;
//Abstrações não devem depender de detalhes. Detalhes (implementações) devem depender de abstrações.

import javax.management.remote.JMXConnectorServer;

public class Main {
    public static void main(String[] args) {

        Connection c1 = new MySQLConnection();
        Connection c2 = new OracleConnection();
        Connection c3 = new PostGreSQL();
        LembraSenha lb = new LembraSenha(c3);
        lb.connectar();


    }
}
