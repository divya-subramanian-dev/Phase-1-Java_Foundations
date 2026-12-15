/* 
Here ,i am building my own car ok,in a car have more behaviours that i want to build it right.
now in a car we play music that i implemented but i dont know in a car how to drive so i didnt implement 
that behaviour ok.
Actually in a car ,driving is the main behaviour, if i remove that , this is not called as car right so
create a behaviour but i dont know that it does so instead of defnition a method,i just decalre the method
and no one should create object for it.
Now another car extends my own car,that car wants to define the drive behaviour

When that extended class allso dont know to drive then make that class also abstract and its subclass
define method for abstract methods in abstract class

ABSTRACT KEYWORD:-
- when only declare method without definition compier show error so use abstract keyword that allow toonly decalre method 
- Must define the method in subclass my have abstract method in inherited class
- If decalre abstract method that must within abstract class else compile time error
- Whichever class extends abstract class must define abstract method
- Cant allow to create object of abstract class
- But allow to create reference type of abstract class
- Its not compulsory to have abstract method in abstract class but when have abstract method that must be abstract class
- abstract class allow both abstract and non-abstract class
- class that are not abstract is called concrete class
- only concreate create object 

ABSTRACTION:-
Abstraction in Java is the core Object-Oriented Programming (OOP) process of hiding internal implementation details and exposing only the essential functionalities to the user. 
It focuses on what an object does rather than how it does it.A classic real-world analogy is driving a car. You interact with the steering wheel and brake pedals (the abstract interface), 
but you do not need to understand the internal mechanics of the engine or fuel injection to drive it.
In Java, abstraction is achieved using two primary mechanisms: Abstract Classes and Interfaces

ABSTRACT CLASS:-(Partial Abstraction)
An abstract class is declared using the abstract keyword. It serves as a blueprint for other classes and cannot be instantiated directly (you cannot use new on it). 
It provides partial abstraction because it can contain a mix of both abstract methods and regular (concrete) methods.
• Abstract Method: A method declared without a body (no implementation). Any concrete subclass that extends the abstract class must override and implement these methods.
• Concrete Method: A regular method with a fully defined body that subclasses inherit automatically

*/
package com.corejava.c04_oops.c03_abstraction;

abstract class Car
{
    public abstract void drive();
    public abstract void fly();

    public void playMusic()
    {
         System.out.println("play music");
    }
}
abstract class WagonR extends Car
{
    public void drive()
    {
        System.out.println("Driving car");
    }
}
class UpdatedWagonR extends WagonR //concrete class
{
    public void fly()
    {
        System.out.println("Flying car");
    }
}
public class AbstractKeyword 
{
    public static void main(String args[])
    {
        Car obj = new UpdatedWagonR();
        obj.drive();
        obj.fly();
        obj.playMusic();
    }
}
