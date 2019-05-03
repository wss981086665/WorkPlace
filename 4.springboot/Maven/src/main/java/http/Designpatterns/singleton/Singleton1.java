package http.Designpatterns.singleton;

public class Singleton1 {

    private Singleton1() {                             //必须是private
        System.out.println("Singleton1 is create");    //创建单例的过程可能会比较慢
    }

    private static Singleton1 instance = new Singleton1();  //instance成员变量必须是static的

    public static Singleton1 getInstance() {                //getInstance()方法必须是static的
        return instance;
    }

}
