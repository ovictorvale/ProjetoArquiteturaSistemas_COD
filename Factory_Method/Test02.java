package Factory_Method;

public class Test02 {

    private Channel channel;

    public Test02(){
        this.channel = ChannelFactory.create();
    }

    public void connect(){
        channel.getMassage();
    }



}
