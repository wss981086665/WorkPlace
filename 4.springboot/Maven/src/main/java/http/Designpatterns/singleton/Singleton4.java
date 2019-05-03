package http.Designpatterns.singleton;

public class Singleton4 {

    private Singleton4() {
        System.out.println("Singleton4 is create");
    }

    private static class Singleton4Holder {
        private static Singleton4 instance = new Singleton4();
    }

    private static Singleton4 getInstance() {
        return Singleton4Holder.instance;
    }

}
