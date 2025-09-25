package Factory_Method;

public abstract class ChannelFactory {

    public static Channel create(){
        return new UDPChannel();
    }


    //A classe factore deve implementar somente um método, caso o sistema tenha ncessidade de ter mais de um método "create"
    // deve-se criar outra classe factore.

}
