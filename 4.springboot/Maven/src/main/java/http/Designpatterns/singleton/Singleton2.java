package http.Designpatterns.singleton;

public class Singleton2 {

    private Singleton2() {
        System.out.println("Singleton2 is create");
    }

    private static Singleton2 instance = new Singleton2();
    public static Singleton2 getInstance() {
        return instance;
    }

    public static void createString() {         //模拟单例类扮演其他角色
        System.out.println("createString in Singleton2");
    }

}
