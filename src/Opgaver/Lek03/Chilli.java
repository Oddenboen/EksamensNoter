package Opgaver.Lek03;

public class Chilli implements Measurable {
    private String navn;
    private int scoville;

    public Chilli(String navn, int scoville) {
        this.navn = navn;
        this.scoville = scoville;
    }

    @Override
    public double getMeasure() {
        return scoville;
    }

    @Override
    public String toString() {
        return navn;
    }
}
