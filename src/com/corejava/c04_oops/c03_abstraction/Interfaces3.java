/* 
NEED OF INTERFACE :-
Here in this example , we need have a developer class with devapps method 
1st to develop appplication we need developer so we hire developer by creating a object for developer class and call devApp method in it
But developer ask 1st i need a laptop to develop application so we need to create a laptop class with method called devApp and create object for it and call devApp method in it
for every developer need a laptop to work so create laptop object for every developer
EX:
class Laptop
{
    public void code()
    {
        System.out.println("code,compile and run");
    }
}
class Desktop
{
    public void code()
    {
        System.out.println("code,compile and run");
    }
}
class Developer
{
    public void devApp(Laptop lap)
    {
        lap.code();
    }
}
public class Interface3 
{
    public static void main(String args[])
    {
        Laptop lap = new Laptop();
        Desktop desk = new Desktop();

        Developer divya = new Developer();
        divya.devApp(lap);
    }   
}
But here do we really need a laptop , in some company have a desktop,we should work on any sytem as developer so we need to create a desktop
object right so developer not depends on laptop they depens on computer so create computer class
*/
// =================== NEED OF INTERFACE/ABSTRACT CLASS ===================
package com.corejava.c04_oops.c03_abstraction;

interface Computer
{
    public abstract void code();
}
class Laptop implements Computer
{
    public void code()
    {
        System.out.println("code,compile and run");
    }
}
class Desktop implements Computer
{
    public void code()
    {
        System.out.println("code,compile and run");
    }
}
class Developer
{
    public void devApp(Computer lap)
    {
        lap.code();
    }
}
public class Interfaces3 
{
    public static void main(String args[])
    {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        // when pass laptop object it call code method of laptop class and when pass desktop object it call code method of desktop class
        Developer divya = new Developer();
        divya.devApp(lap);
        divya.devApp(desk);
    }   
}
