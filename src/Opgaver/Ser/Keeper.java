package Opgaver.Ser;

import java.io.Serializable;

public class Keeper implements Serializable {

    private String name;

    public Keeper(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}