public class ComparablePerson implements Comparable<ComparablePerson> {
    private String navn;
    private int alder;

    public ComparablePerson(String navn, int alder) {
        this.navn = navn;
        this.alder = alder;
    }

    public int getAlder() {
        return alder;
    }

    @Override
    public int compareTo(ComparablePerson other) {
        return this.alder - other.alder;
    }
}

