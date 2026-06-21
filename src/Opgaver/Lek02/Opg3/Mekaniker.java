package Opgaver.Lek02.Opg3;

public class Mekaniker extends Ansat {


    public Mekaniker(String navn, String adresse, int svendePrøveÅr, int timeLøn) {
        super(navn, adresse, svendePrøveÅr, timeLøn);
    }

    @Override
    public int getLoen() {
        return getTimeLøn() * 37;
    }

}
