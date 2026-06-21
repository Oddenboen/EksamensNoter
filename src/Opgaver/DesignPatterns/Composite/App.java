package Opgaver.DesignPatterns.Composite;

public class App {
    public static void main(String[] args) {
        SamletFigur nedersteLag = new SamletFigur("Nederste lag");
        Trekant trekant1 = new Trekant("Første trekant",2,2); //Areal = 2
        Trekant trekant2 = new Trekant("Anden trekant",3,5); //Areal = 7.5
        nedersteLag.add(trekant1);
        nedersteLag.add(trekant2);

        SamletFigur mellemLag = new SamletFigur("Laget i midten");
        Rektangel rektangel = new Rektangel("Rektangel", 5, 6); //Areal = 30
        mellemLag.add(rektangel);
        mellemLag.add(nedersteLag);

        SamletFigur oeversteLag = new SamletFigur("Øverste lag");
        Ellipse ellipse1 = new Ellipse("Første ellipse", 5,7); //Areal 109.95574
        Ellipse ellipse2 = new Ellipse("Anden ellipse", 3, 4); //Areal 37,69911
        oeversteLag.add(mellemLag);
        oeversteLag.add(ellipse1);
        oeversteLag.add(ellipse2);

        System.out.println(nedersteLag.getAreal()); //Burde være 9.5
        nedersteLag.tegn();
        System.out.println();
        System.out.println(mellemLag.getAreal()); //Burde være 39.5
        mellemLag.tegn();
        System.out.println();
        System.out.println(oeversteLag.getAreal()); //Burde være cirka 187.1548
        oeversteLag.tegn();

        System.out.println();
        Trekant enkeltFigur = new Trekant("Enkelt figur", 5,4); //Areal 10
        System.out.println(enkeltFigur.getAreal());
        enkeltFigur.tegn();
    }
}
