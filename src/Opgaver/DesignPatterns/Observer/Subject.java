package Opgaver.DesignPatterns.Observer;

public interface Subject {
    void addObserver(Observer o);

    void removeObserver(Observer o);
}
