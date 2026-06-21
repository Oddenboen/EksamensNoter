package Opgaver.Lek01.Opg3;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Product product1 = new Product(1,"Bamse",19.99);
        Product product2 = new Product(2,"Tandbørste",5.99);
        Product product3 = new Product(3,"Tandpasta",8.99);
        Product product4 = new Product(4,"Kniv",13.99);
        Product product5 = new Product(5,"Ur",299.99);

        Customer customer1 = new Customer("Joe", LocalDate.now());
        Customer customer2 = new Customer("Biden", LocalDate.now());

        Order order = new Order(1);
        Order order2 = new Order(2);

        order.createOrderLine(2,product1);
        order2.createOrderLine(3,product5);

        customer1.addOrder(order);
        customer2.addOrder(order2);
        customer2.addOrder(order);

        FixedDiscount fixedDiscount = new FixedDiscount(100,500);
        PercentDiscount percentDiscount = new PercentDiscount(25);

        customer1.setDiscount(percentDiscount);
        System.out.println(customer1.totalBuy());
        System.out.println(customer1.totalBuyWithDiscount());

        System.out.println();

        System.out.println(customer2.totalBuy());
        System.out.println(customer2.totalBuyWithDiscount());

        System.out.println();

        customer2.setDiscount(fixedDiscount);
        System.out.println(customer2.totalBuy());
        System.out.println(customer2.totalBuyWithDiscount());
    }
}
