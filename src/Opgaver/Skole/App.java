package Opgaver.Skole;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeSet;

public class App {
    public static void main(String[] args) {
//        StuderendeComparator comparator = new StuderendeComparator();
//        TreeSet<Studerende> treeSet = new TreeSet<>(comparator);
//        Studerende studerende1 = new Studerende(1, "Carsten");
//        Studerende studerende2 = new Studerende(2,"Albert");
//        Studerende studerende3 = new Studerende(4, "Esben");
//        Studerende studerende4 = new Studerende(3,"Anne");
//
//        treeSet.add(studerende1);
//        treeSet.add(studerende2);
//        treeSet.add(studerende3);
//        treeSet.add(studerende4);
//
//        System.out.println(treeSet);
        try {
            Scanner scanner = new Scanner(new File("src\\Opgaver\\Skole\\test.txt"));

            int amount = scanner.nextInt();
            HashMap<String, Integer> movieScores = new HashMap<>();
            HashMap<String, Integer> movieCount = new HashMap<>();

            while (scanner.hasNextLine()) {
                scanner.nextLine();
                String movie = scanner.nextLine();
                int score = scanner.nextInt();
                if (!movieScores.containsKey(movie)) {
                    movieScores.put(movie,score);
                    movieCount.put(movie,1);
                } else {
                    int oldScore = movieScores.get(movie);
                    movieScores.put(movie, oldScore + score);
                    int oldCount = movieCount.get(movie);
                    movieCount.put(movie, oldCount + 1);
                }
            }

            for (String s : movieScores.keySet()) {
                System.out.println(s +": " + movieCount.get(s) + " karakterer, gennemsnit " + (double) movieScores.get(s)/movieCount.get(s));
            }

        } catch (FileNotFoundException e) {
            System.out.println("error");
        }

    }
}
