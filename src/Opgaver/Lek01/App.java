package Opgaver.Lek01;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Mekaniker> list = new ArrayList<>();
        Mekaniker mekaniker = new Mekaniker("Joe","Skibidivej 67",2000,100);
        Værkfører værkfører = new Værkfører("Biden","Vejen",1900,101,2000,50);
        list.add(mekaniker);
        list.add(værkfører);
        System.out.println(samletLoen(list));
        Synsmand synsmand = new Synsmand("Obama","Testvej",2002,300,3);
        list.add(synsmand);
        System.out.println(samletLoen(list));
    }

    public static double samletLoen(ArrayList<Mekaniker> list) {
        double retunValue = 0;
        for (Mekaniker mekaniker : list) {
            retunValue += mekaniker.getLoen();
        }
        return retunValue;
    }
}
