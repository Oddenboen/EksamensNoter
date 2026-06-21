package Opgaver.DesignPatterns.Composite;

public class Ellipse extends Figur{
    private int r1;
    private int r2;

    public Ellipse(String navn, int r1, int r2) {
        super(navn);
        this.r1 = r1;
        this.r2 = r2;
    }

    @Override
    public double getAreal() {
        return r1 * r2 * Math.PI;
    }

}
