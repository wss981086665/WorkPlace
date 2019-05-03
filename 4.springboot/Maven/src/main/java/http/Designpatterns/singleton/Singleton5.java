package http.Designpatterns.singleton;

import java.io.Serializable;

public class Singleton5 implements Serializable {

    String name;

    private Singleton5() {
        System.out.println("Singleton5 is create");

        name = "SerSingleton5";
    }

    private static Singleton5 instance = new Singleton5();
    public static Singleton5 getInstance() {
        return instance;
    }

    public static void createString() {
        System.out.println("createString in Singleton5");
    }

    public Object readResolve() {
        return instance;
    }

}
