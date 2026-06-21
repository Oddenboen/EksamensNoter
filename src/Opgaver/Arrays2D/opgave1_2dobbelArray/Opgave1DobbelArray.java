package Opgaver.Arrays2D.opgave1_2dobbelArray;

public class Opgave1DobbelArray {

    public static void main(String[] args) {
        int[][] values = {{0,4,3,9,6}, {1,3,5,2,2}, {3,3,1,0,1}, {0,0,9,7,1}};

        DobbelArrayMethods da = new DobbelArrayMethods();
        System.out.println("Værdien af tabellen udskrives");
        da.udskrivArray(values);

        System.out.println(da.getValueAt(values, 0, 1));
        da.setValueAt(values,2,2,5);
        da.udskrivArray(values);
        System.out.println(da.sumRow(values, 3));
        System.out.println(da.sumCol(values, 4));

    }




}
