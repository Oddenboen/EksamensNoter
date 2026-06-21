package Opgaver.Skole;

import java.util.HashMap;

public class Skole {
    private String navn;
    HashMap<Integer, Studerende> studerendeHashMap;

    public Skole(String navn, HashMap<Integer, Studerende> studerendeHashMap) {
        this.navn = navn;
        this.studerendeHashMap = studerendeHashMap;
    }

    public void addStuderende(Studerende studerende) {
        studerendeHashMap.put(studerende.getStudieNr(),studerende);
    }

    public Studerende findStuderende(int studieNr) {
        return studerendeHashMap.get(studieNr);
    }

    public double gennemsnit() {
        double snit = 0;
        int count = 0;
        for (Studerende s : studerendeHashMap.values()) {
            for (Integer karakter : s.getKarakterer()) {
                snit += karakter;
                count++;
            }
        }
        return snit / count;
    }
}
