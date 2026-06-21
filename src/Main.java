import java.io.*;

public class Main {
    public static void main(String[] args) {

//        String name = "Tester";
//        char symbol = '?';
//
//        MyInterface myInterface = (x,y) ->System.out.println("Hej " +x+y);
//        MyInterface myInterface2 = (x,y) -> System.out.println("Hellloe world" + y+x);
//
//        myInterface.message(name,symbol);
//        myInterface2.message(name,symbol);

//        int[] s1 = {3,7,9,9};
//        int[] s2 = {1,2,4,7,7,8};
//
//        Fletning fletning = new Fletning();
//        System.out.println(Arrays.toString(fletning.fletning(s1, s2)));
//
//        ArrayList<Integer> list1 = new ArrayList<>();
//        ArrayList<Integer> list2 = new ArrayList<>();
//        for (int tal : s1) {
//            list1.add(tal);
//        }
//        for (int tal : s2) {
//            list2.add(tal);
//        }
//
//        System.out.println(fletning.fletning(list1, list2));

//        ComparablePerson comparablePerson = new ComparablePerson("Joe", 10);
//        ComparablePerson comparablePerson2 = new ComparablePerson("Biden", 15);

//
//        HashSet<Integer> testSet = new HashSet<>();
//        testSet.add(34);
//        testSet.add(12);
//
//        System.out.println(testSet.size());
//

//        try {
//            FileWriter writer = new FileWriter("test.txt");
//            writer.write("I like pizza!");
//            writer.close();
//            System.out.println("Succes");
//
//        } catch (IOException e) {
//
//        }

        String filepath = "test.txt";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filepath));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Filen findes ikke");
        } catch (IOException e) {

        }

    }
}
