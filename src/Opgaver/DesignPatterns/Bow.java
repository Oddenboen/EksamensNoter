package Opgaver.DesignPatterns;

public class Bow implements WeaponType{
    @Override
    public void attack() {
        System.out.println("Shoots an arrow");
    }
}
