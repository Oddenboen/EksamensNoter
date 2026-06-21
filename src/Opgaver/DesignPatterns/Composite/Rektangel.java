package Opgaver.DesignPatterns.Composite;

public class Rektangel extends Figur{
    private int laengde;
    private int bredde;

    public Rektangel(String navn, int laengde, int bredde) {
        super(navn);
        this.laengde = laengde;
        this.bredde = bredde;
    }

    @Override
    public double getAreal() {
        return laengde * bredde;
    }
}
