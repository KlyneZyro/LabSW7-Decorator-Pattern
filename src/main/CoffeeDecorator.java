package main;

//The Decorator Abstraction
public abstract class CoffeeDecorator implements Coffee {
 // Holds a reference to the Coffee object being wrapped
 protected Coffee wrappedCoffee; 

 // Constructor to set the object to be wrapped
 public CoffeeDecorator(Coffee coffee) {
     this.wrappedCoffee = coffee;
 }

 // By default, the Decorator methods delegate to the wrapped object.
 // Concrete decorators will override these to add their own cost/description.
 @Override
 public String getDescription() {
     return wrappedCoffee.getDescription();
 }

 @Override
 public double getCost() {
     return wrappedCoffee.getCost();
 }
}