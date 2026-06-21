package Opgaver.Lek02.Opg3;

public class Arbejdsdreng extends Ansat{
    public Arbejdsdreng(String navn, String adresse, int svendePrøveÅr, int timeLøn) {
        super(navn, adresse, svendePrøveÅr, timeLøn);
    }

    @Override
    public int getLoen() {
        return getTimeLøn() * 25;
    }

}
