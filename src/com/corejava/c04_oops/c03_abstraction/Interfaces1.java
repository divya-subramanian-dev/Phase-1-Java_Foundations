/* 
NEED OF INTERFACE:-
Abstract class allows to create both abstract and non-abstract methods right so this is called as
partially abstraction so now have a concept called Interface

Interface :-
- Interface only allows to create abstract method  
- Interface is not a class 
- By default method in interface is public abstract no need to use abstract keyword
- same only declare the method not define method in interface
- create interface as : interface_ keyword interface_name { abstract methods();}
- interface name is also a reference type same as class type
- from interface also not allow to create object for it
- interface only declare the methods class only wants to define the methods
- now how to connect interface and class to define method is implements keyword
- when implement class from interface must define the abstract methods of interface
- create object for implemented child class and assign it to reference type of parent interface and call methods in it
- all the variables inside the interface should be final and static that means only define constant variables  
  inside interfae becaude that allow only static(common values for all object) _ final(constant values)
- since varibales are static call that using classname.variablename
- interface achieves 100% abstraction and multiple inheritance in java

WHY VARIABLES ARE FINAL AND STATIC:-
- if we inmplent the interface by class we only allow to define the methods from interface not variable
- so varibales are always static 
- WHY FINAL : For interface there is no own object so it not have own memory for it then how it store values of variable it do changes
  so it always constant final

*/

// ======================================= ABSTRACTION USING INTERFACE ==========================================
package com.corejava.c04_oops.c03_abstraction;

interface Animals
{
    int age = 22; //final and static by default
    String area = "Chennai";

    void walk(); // public abstract by default
    void fly();
}
class Birds implements Animals
{
    public void walk()
    {
        System.out.println("Animals walk");
    }
    public void fly()
    {
        System.out.println("Birds fly");
    }
}
public class Interfaces1 
{
    public static void main(String args[])
    {
        Animals obj = new Birds();
        obj.walk();
        obj.fly();
        System.out.println("area of animals = " + Animals.area);
        //Animals.area = "bangalore"; 
        System.out.println("age of animals = " + Animals.age);
    }
}
