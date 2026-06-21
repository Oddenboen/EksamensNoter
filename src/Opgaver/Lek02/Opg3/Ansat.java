package Opgaver.Lek02.Opg3;

public abstract class Ansat extends Person {
    private int svendePrøveÅr;
    private int timeLøn;

    public Ansat(String navn, String adresse, int svendePrøveÅr, int timeLøn) {
        super(navn, adresse);
        this.svendePrøveÅr = svendePrøveÅr;
        this.timeLøn = timeLøn;
    }

    public abstract int getLoen();

    public int getSvendePrøveÅr() {
        return svendePrøveÅr;
    }

    public void setSvendePrøveÅr(int svendePrøveÅr) {
        this.svendePrøveÅr = svendePrøveÅr;
    }

    public int getTimeLøn() {
        return timeLøn;
    }

    public void setTimeLøn(int timeLøn) {
        this.timeLøn = timeLøn;
    }
}
