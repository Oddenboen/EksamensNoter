package Opgaver.Generics.snackssupply;

import Opgaver.Generics.snacks.Snack;

public class SnackFactory {

    public <E extends Snack> E[] getNewSnacks(E[] snackContainer) {
        Class objectArrayClass = snackContainer.getClass();
        Class objectType = objectArrayClass.componentType();

        try {
            for (int i = 0; i < snackContainer.length; i++) {
                E newInstance = (E) objectType.getDeclaredConstructor().newInstance();
                snackContainer[i] = newInstance;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return snackContainer;
    }
}
