package Opgaver.DesignPatterns.Observer;

import java.util.HashSet;
import java.util.Set;

public class Saelger implements Observer {
    private String navn;

    public Saelger(String navn) {
        this.navn = navn;
    }

    public String getNavn() {
        return navn;
    }

    @Override
    public void update(Subject s) {
        Set<BogTitel> anbefalinger = new HashSet<>();
        if (s instanceof BogTitel bog) {
            for (Kunde kunde : bog.getKunder()) {
                for (BogTitel bogTitel : kunde.getEjetBoeger()) {
                    if (!bogTitel.equals(bog))
                        anbefalinger.add(bogTitel);
                }
            }
        }
        System.out.println(anbefalinger);
    }
}
