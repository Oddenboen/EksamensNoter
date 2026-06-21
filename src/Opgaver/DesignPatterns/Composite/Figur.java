package Opgaver.DesignPatterns.Composite;

public abstract class Figur {
    private String navn;

    public Figur(String navn) {
        this.navn = navn;
    }

    public String getNavn() {
        return navn;
    }

    public void setNavn(String navn) {
        this.navn = navn;
    }

    public abstract double getAreal();

    public void tegn() {
        System.out.println(navn + " ");
    }
}
