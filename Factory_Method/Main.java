package Factory_Method;

public class Main {
    public static void main(String[] args) {


        Test01 test01 = new Test01();
        Test02 test02 = new Test02();

        test01.connecta();
        test02.connect();
    }
}
