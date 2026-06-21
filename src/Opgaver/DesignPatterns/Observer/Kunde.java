package Opgaver.DesignPatterns.Observer;

import java.util.ArrayList;

public class Kunde {
    private String navn;
    private ArrayList<BogTitel> ejetBoeger;

    public Kunde(String navn) {
        this.navn = navn;
        ejetBoeger = new ArrayList<>();
    }

    public ArrayList<BogTitel> getEjetBoeger() {
        return new ArrayList<>(ejetBoeger);
    }

    public void koebtBog(BogTitel bogTitel) {
        if (!ejetBoeger.contains(bogTitel))
            ejetBoeger.add(bogTitel);
    }

    public String getNavn() {
        return navn;
    }
}
