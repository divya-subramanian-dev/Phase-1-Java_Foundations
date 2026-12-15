/* 
Throws Exception :-
-> throws keyword is used to declare an exception that might occur in a method.
-> It is used in method signature to indicate that the method might throw an exception. Ex: public void myMethod() throws IOException
-> The method which declares an exception using throws keyword must be called by another method which either handles the exception using try-catch block or declares the same exception using throws keyword.
-> throws keyword is used to propagate an exception from one method to another.
-> It dugging the exception from one method to another method until it is handled by a try-catch block or it reaches the main method and terminates the program.
Example:-
if one method have expection in code that method didnt want to handle that exception using try catch then that method throws expection
but which method calls the original exception method that should handle exception using try-catch 
*/
package com.corejava.c08_exceptions;

class classLoad1
{
    public void load1() throws ClassNotFoundException
    {
        Class.forName("Demo");
    }
}
class classLoad2
{
    public void load2() throws ClassNotFoundException
    {
        classLoad1 l1 = new classLoad1();
        l1.load1();
    }
}
public class ThrowsException 
{
    static{
        System.out.println("Class is loaded");
    }
    public static void main(String args[]) // throws ClassNotFoundException - this is not good to throws exception in main method(JVM shows printstacktrace() errror)
    {
        classLoad2 l2 = new classLoad2();
        try
        {
          l2.load2();
        }
        catch(ClassNotFoundException e)
        {
            e.printStackTrace(); // it print all method call levels clearly shows which method have exception
        }
    }
}
