package lecture3;

public class Main {
    public static void main(String[] args) {

        // Our coffee shop
        CoffeeShop shop = new CoffeeShop("Java Cafe");

        // Our tables
        CoffeeShop.Table t1 = new CoffeeShop.Table(1,4);
        CoffeeShop.Table t2 = new CoffeeShop.Table(2,2);
        CoffeeShop.Table t3 = new CoffeeShop.Table(3,6);

        // Let's add our tables
        shop.addTable(t1);
        shop.addTable(t2);
        shop.addTable(t3);

        //Let's add orders
        t1.addOrder("Kolya", "Latte",4.5);
        t1.addOrder("Petya", "Espresso",2.0);

        t2.addOrder("Alice","Cappuccino",4.5);
        t2.addOrder("Lena","Chai Latte",5.0);
       // t2.addOrder("Yasuke","Matcha Latte",6.0); // Third person to check for capacity

        t3.addOrder("Maria","Mocha",4.5);
        t3.addOrder("Bob","Americano",2.5);


        //Display all the orders before sorting:
        System.out.println("\nBefore sorting the orders:");
        shop.displayAllTables();

        //Sort all the orders with the anonymous class
        shop.sortAllOrdersByPrice();

        //Display all the orders after sorting:
        System.out.println("\nAfter sorting the orders by price:");
        shop.displayAllTables();
    }
}
