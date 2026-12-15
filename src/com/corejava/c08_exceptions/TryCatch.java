/*
TRY BLOCK:-
-> write critcal statement in try block 
-> said compiler dont stop stmt exection
-> try to execute this critical stmt

CATCH BLOCK:-
-> incase, after try to execute critcal stmt ,cause Errors it throws exceptions
-> so handle (catch the error) it using catch block like if exceptions occcur return something like if else block(print error message) and continue the execution of next stmt
-> create multiple catch block for single try block based on different statement with different exception type.

Exception is the root class of all exception classes . ALl other exception classes are derived from this class. So, if we want to catch all the exceptions, we can use Exception class in catch block.
Always catch the most specific exception first and then the more general exception. If we catch the general exception first, then the specific exception will never be caught.
*/
package com.corejava.c08_exceptions;

public class TryCatch
{
    public static void main(String args[])
    {
        int i = 0; // -> normal stmt
        int j =0 ;
        String str = null;

        int nums[] = new int[5];

        try
        {
            j = 18/i; // -> arithmetic exception
            System.out.println(nums[5]); // outof bound error
            System.out.println(str.length()); // nullpointer exception
        }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Stay in array size limit");
        }
        catch(NullPointerException e)
        {
            System.out.println("Null pointer exception");
        }
        catch(Exception e)
        {
            System.out.println("Something went wrong");
        }
        System.out.println(j);
        System.out.println("Bye");
    }
}
