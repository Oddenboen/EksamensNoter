package Opgaver.Skole;

import java.util.ArrayList;
import java.util.List;

public class Studerende {
    private int studieNr;
    private String navn;
    private List<Integer> karakterer;

    public Studerende(int studieNr, String navn) {
        this.studieNr = studieNr;
        this.navn = navn;
        this.karakterer = new ArrayList<>();
    }

    public int getStudieNr() {
        return studieNr;
    }

    public ArrayList<Integer> getKarakterer() {
        return new ArrayList<>(karakterer);
    }

    public String getNavn() {
        return navn;
    }

    @Override
    public String toString() {
        return navn + " nr: " + studieNr;
    }
}
