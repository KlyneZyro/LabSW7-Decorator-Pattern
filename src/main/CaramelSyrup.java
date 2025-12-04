package main;

//A Concrete Decorator
public class CaramelSyrup extends CoffeeDecorator {

 public CaramelSyrup(Coffee coffee) {
     super(coffee);
 }

 @Override
 public String getDescription() {
     // Adds "Caramel Syrup" to the wrapped coffee's description
     return wrappedCoffee.getDescription() + ", Caramel Syrup"; 
 }

 @Override
 public double getCost() {
     // Adds ₱40.00 to the wrapped coffee's cost
     return wrappedCoffee.getCost() + 40.00;
 }
}