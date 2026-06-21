package Opgaver.Lek02.Opg4;

public abstract class GeometriskFigur {
    private int x;
    private int y;

    public GeometriskFigur(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract double getAreal();

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
