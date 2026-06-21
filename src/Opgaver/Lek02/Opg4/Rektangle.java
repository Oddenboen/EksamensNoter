package Opgaver.Lek02.Opg4;

public class Rektangle extends GeometriskFigur{
    private int length1;
    private int length2;

    public Rektangle(int x, int y, int length1, int length2) {
        super(x, y);
        this.length1 = length1;
        this.length2 = length2;
    }

    public double getAreal() {
        return length1 * length2;
    }

    public int getLength1() {
        return length1;
    }

    public void setLength1(int length1) {
        this.length1 = length1;
    }

    public int getLength2() {
        return length2;
    }

    public void setLength2(int length2) {
        this.length2 = length2;
    }
}
