/*
ENUMERATIONS:- 
- enums are the named constants in java
- when we know , we have a specific constants we want to use enums instead of creating separate objects for it use enums
- usually if have more constants we create a class with multiple objects 
- but to make it simple use enums to define all the names constants, this is prebuild
- instead of writing string or object we simple write status it makes easy
- enum is a class and that constant values are object here so while create object for enum we use only reference of enum and use particular object 
- ordinal prints index position of objects in enum
- enum is class but not allow to extend other class but allow to create constructor ,define methods , define variables
- By default enum extends Enum class so we have more methods to use it 
EX: Status s = Status.Running;
In network concepts, have error codes like 404, 500, 200 etc. for this status codes have a names also
likewise if have constants in java , we can use enums to give names to those constants.

*/

// Status is a class and Running,Failed,Pending,Success are objects or named constants
// For each objects have index number order number - print that using ordinal()
// values() method display the array of named constants
package com.corejava.c06_advanced;

enum Status
{
    Running,Failed,Pending,Success;
}
//Constant are objects so we pass price as argument to it , but how it knows it is price
//for that we create price variable
//macbook - this is object (2000) - this is constructor we passing a value 
//if not mention price value for any constants it show error so create a default constructor
// We created objects in same class itself so that private constructor works
enum Laptop
{
    // Macbook(2000),XPS(2200),Surface(1500),Thinkpad(1000);
    Macbook(2000),XPS(2200),Surface,Thinkpad(1000);
    
    private int price;

    private Laptop() 
    {
        price = 500;
        System.out.println("In default constructor");
    }

    private Laptop(int price) 
    {
        this.price = price;
        System.out.println("In parameterized constructor " + this.name());
    }

    public int getPrice() 
    {
        return price;
    }

    public void setPrice(int price) 
    {
        this.price = price;
    } 

}
public class Enums 
{
    public static void main(String args[])
    {
        // ============ enum ===================== 
        Status s = Status.Running;
        System.out.println("Running status = " + s);
        System.out.println("Running status = " + s.ordinal());
        Status arr[] = Status.values(); // it is array display all objects in enum
        for(Status stat: arr)
        {
            System.out.println(stat + ":" + stat.ordinal());
        }

        //=============== ENUM WITH IF ELSE STATEMENT - COMPARE STATUS  ====================
        Status code = Status.Pending;
        if(code == Status.Running)
            System.out.println("All good");
        else if(code == Status.Failed)
            System.out.println("Try again");
        else if(code == Status.Pending)
            System.out.println("Please Wait");
        else 
            System.out.println("Done");

        //=============== ENUM WITH SWITCH STATEMENT ====================
        Status code1 = Status.Success;
        switch(code1)
        {
            case Running:
                System.out.println("All good");
                break;
            case Failed:
                System.out.println("Try again");
                break;
            case Pending:
                System.out.println("Please Wait");
                break;
            default:
                System.out.println("Done");
        }

        //=============== BY DEFAULT ENUM EXTENDS ENUM CLASS - so we have more methods from enum class  ====================
        System.out.println(code1.getClass().getSuperclass());

        Laptop lap = Laptop.Macbook;
        System.out.println(lap + ":" + lap.getPrice());

        for(Laptop lap1 : Laptop.values())
        {
            System.out.println(lap1 + ":" + lap1.getPrice());
        }
    }
}
