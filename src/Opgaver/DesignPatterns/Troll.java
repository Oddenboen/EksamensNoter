package Opgaver.DesignPatterns;

public class Troll {
    private int hp;
    private WeaponType weaponType;

    public Troll(int hp) {
        this.hp = hp;
    }

    public Troll(int hp, WeaponType weaponType) {
        this.hp = hp;
        this.weaponType = weaponType;
    }

    public void attack() {
        System.out.print("The troll: ");
        weaponType.attack();
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public WeaponType getWeaponType() {
        return weaponType;
    }

    public void setWeaponType(WeaponType weaponType) {
        this.weaponType = weaponType;
    }
}
