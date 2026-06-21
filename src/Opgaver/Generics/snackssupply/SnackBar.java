package Opgaver.Generics.snackssupply;

import Opgaver.Generics.snacks.Snack;

public class SnackBar<E extends Snack & Comparable<E>> {

    public void sortSnacks(E[] snackContaioner) {
        for (int i = 1; i < snackContaioner.length; i++) {
            E next = snackContaioner[i];
            int j = i;
            boolean found = false;
            while (!found && j > 0) {
                if (next.compareTo(snackContaioner[j-1]) >= 0) {
                    found = true;
                } else {
                    snackContaioner[j] = snackContaioner[j-1];
                    j--;
                }
            }
            snackContaioner[j] = next;
        }
    }
}
