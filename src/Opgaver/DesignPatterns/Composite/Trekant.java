package Opgaver.DesignPatterns.Composite;

public class Trekant extends Figur {
    private int hoejde;
    private int bredde;

    public Trekant(String navn, int hoejde, int bredde) {
        super(navn);
        this.hoejde = hoejde;
        this.bredde = bredde;
    }

    @Override
    public double getAreal() {
        return (double) (hoejde * bredde) / 2;
    }
}
