/*
PRIMITIVE TYPE:-
primitive type is not a object so java is not purely object oriented programming ,
every class in java extends object class but not primitive types.
actually this is good because no need to store it as object in heap memory , it saves time.

INTRODUCE OF WRAPPER CLASSES:-
- certain frameworks in java, only use objects not primitive types Ex :collection framework only use object type
- so we wrapper class is introduced
- For every primitive type have a class for it (wrapper class), that class extends object class

PRIMITIVE WRAPPER
byte - Byte
int  - Integer
long - Long
short - Short
char - Character
double - Double
float - Float
boolean - Boolean

AUTOBOXING:-
- every time taking a primitive value store it in object is called boxing
Ex: boxing
int num = 7 ; // primitive variable
Integer num1 = new Integer(num);  //wrapper class extend object class
Ex: Autoboxing
int num = 7 ; // primitive variable
Integer num1 = num ;  //wrapper class extend object class

UNBOXING:-
- every time storing the object class into primitive type
- object type to primitive type
EX:unboxing
int number = y1.intValue();
EX:Auto unboxing
int number2 = y1;

Integer.parseInt(str); :-
- convert other type into integer type 
EX:
String str = "12";
int num = Integer.parseInt(str);

*/
package com.corejava.c02_arraysandstrings;

public class WrapperClass 
{
    public static void main(String args[])
    {
        // ================== AUTOBOXING =======================
        int x = 7 ; // primitive variable
        //Integer x1 = new Integer(x); // this is class so create like object with new keyword 
        System.out.println("boxing  = " + x);

        int y = 8 ; // primitive variable
        Integer y1 = y ;  //wrapper class extend object class
        System.out.println("Auto boxing  = " +  y1);

        // ================== UNBOXING =======================
        int number1 = y1.intValue();
        System.out.println("Unboxing  = " +  number1);

        // ================== AUTO UNBOXING =======================
        int number2 = y1;
        System.out.println("Auto Unboxing  = " +  number2);


        // Number stored in string format now want to store string in int 
        String str = "12";
        int num = Integer.parseInt(str);
        System.out.println("string to int conversion using parseInt = " + num * 2);
    }
}
