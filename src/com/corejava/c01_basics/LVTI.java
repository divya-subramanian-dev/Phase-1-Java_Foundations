/*
We know java is statistically typed language means want to declare variables with data type without type java shows error
but above java10 found new feature called LOcal variable type inference means for local variables no need to declare with data type just initialize with "VAR" keyword
compiler automatically declare type based on initialized value.
VAR keyword:-
-> while use VAR keyword must initialize value to variables ,only declaration is not allowed
-> Not allow to use "VAR" as class name
-> Allow to use "VAR" as variable name
-> Not allow to use "VAR" for instance variable
-> Allow to declare VAR for class reference, array reference ,list reference etc..
*/
package com.corejava.c01_basics;

import java.util.*;
import java.util.Arrays;
// class var -> shows error 
// {

// }
class Alien
{
    public void show()
    {
        System.out.println("Hi Divya");
    }
}
public class LVTI 
{
    //var name = "divya";(instance variable not allowed)
    public static void main(String args[])
    {
        int age = 22;
        var name ="Divya"; // local variable allowed
        String var = "keyword";

        System.out.println("name:" + name + "," + "age: " + age + "," + "var : " + var);

        float pi = 3.12f;
        //var area; // shows error
        System.out.println(pi);

        Alien obj1 = new Alien();
        var obj2 = new Alien(); // allow to use var as class reference
        obj1.show();
        obj2.show();

        List<Integer> list1 = new ArrayList<Integer>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        var list2 = Arrays.asList(1,2,3,4); // allow to use var as any collection reference
        System.out.println(list1);
        System.out.println(list2);
    }
}
