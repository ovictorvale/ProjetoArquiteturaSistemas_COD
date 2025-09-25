package Factory_Method;

public class Test01 {

    private Channel channel;

    public Test01(){
        this.channel = ChannelFactory.create();
    }

    public void connecta(){
        channel.getMassage();
    }

}
