package Opgaver.Lek03;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
//        Measurable[] test = {new Chilli("Test1", 10), new Chilli("Test2", 500), new Chilli("TEst3", 2000)};
//        System.out.println(max(test));
//        System.out.println(avg(test));
        Customer test = new Customer("Test", "Cester", 1);

        Customer[] customers = {new Customer("Joe", "Diden", 20), new Customer("Aoe", "Ziden", 70), new Customer("Bo", "Bbe", 30), test};

        System.out.println(Arrays.toString(afterCustomer(customers, test)));
    }

    public static Customer[] afterCustomer(Customer[] customers, Customer customer) {
        Customer[] tempArr = new Customer[customers.length];
        int index = 0;
        for (Customer c : customers) {
            if (customer.compareTo(c) < 0) {
                tempArr[index] = c;
                index++;
            }
        }
        Customer[] returnArr = new Customer[index];
        for (int i = 0; i < index; i++) {
            returnArr[i] = tempArr[i];
        }
        return returnArr;
    }

    public static Customer lastCustomer(Customer[] customers) {
        Customer last = customers[0];
        for (Customer customer : customers) {
            if (last.compareTo(customer) < 0) {
                last = customer;
            }
        }
        return last;
    }

    public static Measurable max(Measurable[] objects) {
        Measurable strongest = objects[0];

        for (Measurable measurable : objects) {
            if (measurable.getMeasure() > strongest.getMeasure()) {
                strongest = measurable;
            }
        }
        return strongest;
    }

    public static double avg(Measurable[] objects) {
        double total = 0;
        int count = 0;

        for (Measurable measurable : objects) {
            total += measurable.getMeasure();
            count++;
        }
        return total / count;
    }
}
