package Opgaver.DesignPatterns;

public class App {
    public static void main(String[] args) {
        WeaponType axe = new Axe();
        Troll troll1 = new Troll(20);
        Troll troll2 = new Troll(200, axe);
        troll2.attack();
        troll2.setWeaponType(new Bow());
        troll2.attack();

        WeaponType hammer = () -> System.out.println("Swings his hammer");

        troll1.setWeaponType(hammer);
        troll1.attack();

    }
}
