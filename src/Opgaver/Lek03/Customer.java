package Opgaver.Lek03;

public class Customer implements Comparable<Customer> {
    private String fornavn;
    private String efternavn;
    private int alder;

    public Customer(String fornavn, String efternavn, int alder) {
        this.fornavn = fornavn;
        this.efternavn = efternavn;
        this.alder = alder;
    }

    public String getFornavn() {
        return fornavn;
    }

    public String getEfternavn() {
        return efternavn;
    }

    public int getAlder() {
        return alder;
    }

    @Override
    public int compareTo(Customer o) {
        if (this.fornavn.compareTo(o.getFornavn()) == 0 && this.efternavn.compareTo(o.getEfternavn()) == 0) {
            return this.alder - o.getAlder();
        }

        if (this.efternavn.compareTo(o.getEfternavn()) == 0) {
            return this.fornavn.compareTo(o.getFornavn());
        }

        return this.efternavn.compareTo(o.getEfternavn());
    }

    @Override
    public String toString() {
        return efternavn + " " + fornavn + " Alder: " + alder;
    }
}
