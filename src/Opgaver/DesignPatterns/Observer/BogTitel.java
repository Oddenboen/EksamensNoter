package Opgaver.DesignPatterns.Observer;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class BogTitel implements Subject {
    private String titel;
    private int antal;
    private Set<Observer> observers;
    private ArrayList<Kunde> kunder;

    public BogTitel(String titel, int antal) {
        this.titel = titel;
        this.antal = antal;
        observers = new HashSet<>();
        kunder = new ArrayList<>();
    }

    public String getTitel() {
        return titel;
    }

    public int getAntal() {
        return antal;
    }

    public void indkoebTilLager(int antal) {
        this.antal += antal;
    }

    public void etKoeb(Kunde kunde) {
        if (!kunder.contains(kunde)) {
            kunder.add(kunde);
        }
        kunde.koebtBog(this);
        antal--;
        notifyObservers();
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    public ArrayList<Kunde> getKunder() {
        return new ArrayList<>(kunder);
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public String toString() {
        return titel;
    }
}
