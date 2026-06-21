package Opgaver.Lek01;

public class Værkfører extends Mekaniker {
    private int udNævnelse;
    private int tillægPrUge;

    public Værkfører(String navn, String adresse, int svendePrøveÅr, int timeLøn, int udNævnelse, int tillægPrUge) {
        super(navn, adresse, svendePrøveÅr, timeLøn);
        this.udNævnelse = udNævnelse;
        this.tillægPrUge = tillægPrUge;
    }

    @Override
    public int getLoen() {
        return getTimeLøn() * 37 + tillægPrUge;
    }

    public int getUdNævnelse() {
        return udNævnelse;
    }

    public void setUdNævnelse(int udNævnelse) {
        this.udNævnelse = udNævnelse;
    }

    public int getTillægPrUge() {
        return tillægPrUge;
    }

    public void setTillægPrUge(int tillægPrUge) {
        this.tillægPrUge = tillægPrUge;
    }
}
