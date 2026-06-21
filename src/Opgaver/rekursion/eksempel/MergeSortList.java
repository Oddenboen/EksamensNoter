package Opgaver.rekursion.eksempel;

import java.util.ArrayList;

public class MergeSortList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(8);
        list.add(56);
        list.add(45);
        list.add(34);
        list.add(15);
        list.add(12);
        list.add(34);
        list.add(44);

        System.out.println(list);
        fletteSort(list);
        System.out.println(list);
    }

    public static void fletteSort(ArrayList<Integer> list) {
        mergeSort(list, 0, list.size() - 1);
    }

    public static void mergeSort(ArrayList<Integer> list, int low, int high) {
        if (low < high) {
            int middle = (low + high) / 2;
            mergeSort(list, low, middle);
            mergeSort(list, middle + 1, high);
            merge(list, low, middle, high);
        }
    }

    private static void merge(ArrayList<Integer> list, int low, int middle, int high) {
        ArrayList<Integer> temp = new ArrayList<>();
        int i1 = low;
        int i2 = middle + 1;

        while (i1 <= middle && i2 <= high) {
            if (list.get(i1) < list.get(i2)) {
                temp.add(list.get(i1));
                i1++;
            } else {
                temp.add(list.get(i2));
                i2++;
            }
        }

        while (i1 <= middle) {
            temp.add(list.get(i1));
            i1++;
        }
        while (i2 <= middle) {
            temp.add(list.get(i2));
            i2++;
        }

        for (int i = 0; i < temp.size(); i++) {
            list.set(low + i, temp.get(i));
        }
    }
}
