package Opgaver.Lek02.Opg4;

public class Kvadrat extends GeometriskFigur {
    private int length;

    public Kvadrat(int x, int y, int length) {
        super(x, y);
        this.length = length;
    }

    @Override
    public double getAreal() {
        return length * length;
    }
}
