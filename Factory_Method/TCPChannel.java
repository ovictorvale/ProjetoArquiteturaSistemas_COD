package Factory_Method;

public class TCPChannel implements Channel {

    @Override
    public void getMassage() {
        System.out.println("Aqui você está usando o cança TCP");
    }
}
