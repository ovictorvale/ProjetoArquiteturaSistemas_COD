package Factory_Method;

public class UDPChannel implements Channel {

    @Override
    public void getMassage() {
        System.out.println("Aqui você está usando o canal UDP");
    }
}
