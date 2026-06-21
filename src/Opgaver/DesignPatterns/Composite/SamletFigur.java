package Opgaver.DesignPatterns.Composite;

import java.util.ArrayList;
import java.util.List;

public class SamletFigur extends Figur{
    List<Figur> figurer;

    public SamletFigur(String navn) {
        super(navn);
        figurer = new ArrayList<>();
    }

    public void add(Figur figur) {
        figurer.add(figur);
    }

    @Override
    public void tegn() {
        for (Figur figur : figurer) {
            figur.tegn();
        }
    }

    @Override
    public double getAreal() {
        double sum = 0;
        for (Figur figur : figurer) {
            sum += figur.getAreal();
        }
        return sum;
    }
}
