package Opgaver.Lek01;

public class Synsmand extends Mekaniker{
    private int synDenneUge;

    public Synsmand(String navn, String adresse, int svendePrøveÅr, int timeLøn, int synDenneUge) {
        super(navn, adresse, svendePrøveÅr, timeLøn);
        this.synDenneUge = synDenneUge;
    }

    @Override
    public int getLoen() {
        return getTimeLøn() * 37 + synDenneUge * 29;
    }

    public int getSynDenneUge() {
        return synDenneUge;
    }

    public void setSynDenneUge(int synDenneUge) {
        this.synDenneUge = synDenneUge;
    }
}
