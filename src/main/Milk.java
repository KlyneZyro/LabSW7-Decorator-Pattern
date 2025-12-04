package main;

//A Concrete Decorator
public class Milk extends CoffeeDecorator {

 public Milk(Coffee coffee) {
     super(coffee);
 }

 @Override
 public String getDescription() {
     // Adds "Milk" to the wrapped coffee's description
     return wrappedCoffee.getDescription() + ", Milk"; 
 }

 @Override
 public double getCost() {
     // Adds ₱25.00 to the wrapped coffee's cost
     return wrappedCoffee.getCost() + 25.00; 
 }
}