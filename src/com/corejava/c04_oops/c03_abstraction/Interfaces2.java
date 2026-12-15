/*
class to class - use extends keywords
class to interface - use implements keywords
interface to interface - use extends keywords
*/
// ======================================= MULTIPLE INHERITANCE USING INTERFACE ==========================================
package com.corejava.c04_oops.c03_abstraction;

interface Animal
{
    int age = 22; //final and static by default
    String area = "Chennai";

    void walk(); // public abstract by default
    void run();
}
interface Flight
{
    void fly();
}
interface Swimmer extends Flight
{
    void swim(); // public abstract by default
}
class Bird implements Animal,Swimmer
{
    public void walk()
    {
        System.out.println("Animals walk");
    }
    public void run()
    {
        System.out.println("Animals run");
    }
    public void fly()
    {
        System.out.println("Birds fly");
    }
    public void swim()
    {
        System.out.println("Birds swim");
    }
}
public class Interfaces2
{
    public static void main(String args[])
    {
        // if create object for Animals interface, only walk and run methods are accessible
        // fly method is not accessible through Animals reference
        Animal obj = new Bird();
        obj.walk();
        obj.run();
        // obj.fly(); // not allowed, compile-time error

        // if create object for Swimmer interface, only fly method is accessible
        Swimmer obj2 = new Bird();
        obj2.fly();
        // obj2.walk(); // not allowed, compile-time error
        // obj2.run(); // not allowed, compile-time error

        // if create object for Birds class, all methods are accessible
        Bird obj3 = new Bird();
        obj3.walk();
        obj3.run();
        obj3.fly();
        obj3.swim();
        // all methods are accessible through Birds reference
    }
}