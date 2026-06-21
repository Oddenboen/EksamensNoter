package Opgaver.DesignPatterns.Observer;

public class App {
    public static void main(String[] args) {
        Observer hansen = new Saelger("Hansen");
        Observer jensen = new Indkoeber("Jensen");
        BogTitel andersAnd = new BogTitel("Anders And", 6);
        BogTitel java = new BogTitel("Java",8);
        BogTitel test = new BogTitel("Test", 10);
        Kunde hest1 = new Kunde("Læsehest1");
        Kunde hest2 = new Kunde("Læsehest2");
        Kunde hest3 = new Kunde("Læsehest3");
        Kunde hest4 = new Kunde("Læsehest 4");

        andersAnd.addObserver(jensen);
        andersAnd.addObserver(hansen);
        java.addObserver(jensen);
        test.addObserver(hansen);


        java.etKoeb(hest1);
        java.etKoeb(hest2);
        java.etKoeb(hest3);
        andersAnd.etKoeb(hest1);
        andersAnd.etKoeb(hest2);
        andersAnd.etKoeb(hest3);
        test.etKoeb(hest1);
        test.etKoeb(hest4);
    }

}
