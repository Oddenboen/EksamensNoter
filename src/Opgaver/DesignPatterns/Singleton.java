package Opgaver.DesignPatterns;

public class Singleton {
    private String name;
    private static Singleton INSTANCE;

    private Singleton() {
    }

    public static Singleton newInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Singleton();
        }
        return INSTANCE;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
