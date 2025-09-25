package Ex05_DIP;

import javax.management.remote.JMXConnectorServerMBean;

public class OracleConnection implements Connection {
    public void connectar(){
        System.out.println("Conectando com Oracle");
    }

}
