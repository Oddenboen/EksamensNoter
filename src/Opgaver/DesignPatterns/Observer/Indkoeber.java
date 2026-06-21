package Opgaver.DesignPatterns.Observer;

public class Indkoeber implements Observer{
    private String navn;

    public Indkoeber(String navn) {
        this.navn = navn;
    }

    @Override
    public void update(Subject s) {
        if (s instanceof BogTitel bog) {
            if (bog.getAntal() < 6) {
                bog.indkoebTilLager(10);
            }
        }
    }
}
