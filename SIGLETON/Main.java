package SIGLETON;

public class Main {
    public static void main(String[] args) {

//        Logger lg = Logger.getInstance();
        Test01 t1 = new Test01();
        Test02 t2 = new Test02();
        Test03 t3 = new Test03();

        t1.escreveLog();
        t2.escreveLog();
        t3.escreveLog();

    }

}
