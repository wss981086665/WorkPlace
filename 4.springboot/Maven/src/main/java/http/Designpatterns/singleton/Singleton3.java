package http.Designpatterns.singleton;

public class Singleton3 {

    private Singleton3() {
        System.out.println("Singleton3 is create");
    }

    private static Singleton3 instance = null;
    public static synchronized Singleton3 getInstance() {
        if(instance == null) {
            instance = new Singleton3();
        }
        return instance;
    }

}
