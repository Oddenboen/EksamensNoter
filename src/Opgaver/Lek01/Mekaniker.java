package Opgaver.Lek01;

public class Mekaniker extends Person {
    private int svendePrøveÅr;
    private int timeLøn;

    public Mekaniker(String navn, String adresse, int svendePrøveÅr, int timeLøn) {
        super(navn, adresse);
        this.svendePrøveÅr = svendePrøveÅr;
        this.timeLøn = timeLøn;
    }

    public int getLoen() {
        return timeLøn * 37;
    }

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
