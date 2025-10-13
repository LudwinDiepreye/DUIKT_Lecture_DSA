package lecture3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CoffeeShop {
    private String name;
    private List<Table> listOfTables = new ArrayList<>() ;

    static {
        System.out.println("CoffeeShop Management system is starting.....");
    }

    public CoffeeShop(String name) { // Constructor
        this.name = name;
         System.out.println("Welcome to " + name + " CoffeeShop!");
    }

    // Add Table
    public void addTable(Table table){
        listOfTables.add(table);
    }

    // Display All Tables
    public void displayAllTables(){
        System.out.println("Tables in " + name + " CoffeeShop: ");
        listOfTables.forEach((table -> table.displayAllOrders()));
    }

    // Nested Class Table
    public static class Table { //Public nested class
        private int tableNumber;
        private int capacity;
        private List<Order> orders = new ArrayList<>() ;

        { // Instance Initializer
            System.out.println("A new table has been created");
        }

        public Table(int tableNumber, int capacity) {
            this.tableNumber = tableNumber;
            this.capacity = capacity;
        }

        public void addOrder(String clientName, String drinkName, double price) {
          if(orders.size() < capacity){
              Order order = new Order(clientName, drinkName, price);
              orders.add(order);
          }else {
              System.out.println("Table №" + tableNumber + " is full, cannot make order for " + clientName);
          }
        }

        // Lambda to print all orders
        public void displayAllOrders(){
        System.out.println("Table №" + tableNumber + "(Capacity: " + capacity + ")");
        orders.forEach(order -> order.displayOrder());
        System.out.println();
        }
        public class Order{
            private String clientName;
            private String drinkName;
            private double drinkPrice;

            public Order(String clientName, String drinkName, double drinkPrice) {
                this.clientName = clientName;
                this.drinkName = drinkName;
                this.drinkPrice = drinkPrice;
            }
            public double getDrinkPrice (){
                return drinkPrice;
            }

            public void displayOrder(){
                // Using here qualified this
                System.out.println("Order from Table №" + Table.this.tableNumber + ": " + clientName + " ordered a " + drinkName + " at €" + drinkPrice);
            }
        }

        public List<Order> getAllOrders(){ // We put it here as all the Orders belongs to Table and not to Order
            return  orders;
        }
    }
    //Anonymous class to sort by price
    public void sortAllOrdersByPrice(){
        for(Table table: listOfTables){
            table.getAllOrders().sort(new Comparator<Table.Order>() {
                @Override
                public int compare(Table.Order o1, Table.Order o2) {
                    return Double.compare(o1.getDrinkPrice(), o2.getDrinkPrice());
                }
            });
        }
        System.out.println("All orders sorted by price!");
    }
}
