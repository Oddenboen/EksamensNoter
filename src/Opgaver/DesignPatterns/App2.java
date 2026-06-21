package Opgaver.DesignPatterns;

public class App2 {

    public void print() {
        Singleton singleton = Singleton.newInstance();
        System.out.println(singleton.getName());
    }
}
