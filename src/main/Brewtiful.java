package main;

//Client/Main Class
public class Brewtiful {
 public static void main(String[] args) {
     // 1. Start with a basic Black Coffee
     Coffee basicCoffee = new BlackCoffee();

     System.out.println("--- Order 1: Simple Black Coffee ---");
     System.out.println("Description: " + basicCoffee.getDescription());
     System.out.println("Cost: ₱" + basicCoffee.getCost());
     System.out.println();

     // 2. Customize the order: Espresso with Milk and Caramel Syrup
     // A Black Coffee 
     Coffee customOrder = new BlackCoffee();

     // Wrap the coffee with Milk
     customOrder = new Milk(customOrder);

     // Wrap the Milk-enhanced coffee with Caramel Syrup
     customOrder = new CaramelSyrup(customOrder);

     System.out.println("--- Order 2: Custom Combo (Black Coffee + Milk + Caramel Syrup) ---");
     System.out.println("Description: " + customOrder.getDescription());
     System.out.println("Cost: ₱" + customOrder.getCost());
     System.out.println();

     // Example: Another order with Milk and then another Milk! (Combinability)
     Coffee extraMilkOrder = new BlackCoffee();
     extraMilkOrder = new Milk(extraMilkOrder);
     extraMilkOrder = new Milk(extraMilkOrder);

     System.out.println("--- Order 3: Double Milk Black Coffee ---");
     System.out.println("Description: " + extraMilkOrder.getDescription());
     System.out.println("Cost: ₱" + extraMilkOrder.getCost());
 }
}