/* 
Throw Exception :-
-> throw keyword is used to throw an exception explicitly.
-> throw keyword is used to throw an exception explicitly. It is followed by an instance of Exception class or its subclass. Ex: throw new ArithmeticException();
-> It accepts constructor of exception class as argument. Ex: throw new ArithmeticException("Cannot divide by zero");
-> throw keyword is used inside the method body or if statement.
-> The method or if statment which throws an exception must be enclosed in try-catch block or the method must declare the exception using throws keyword.
-> method which contain throw exceptions that exception is catch by catch block then catch block handle the exception.

OWN EXCEPTION CLASS:-
-> we can create our own exception class by extending Exception class.
-> we want to create constructor in our own exception class which accept message as argument and pass it to super class constructor.
-> super class constructor handles our message.
-> Use catch block to catch our own exception class and print the message.
-> Create object of our own exception class and throw it using throw keyword.
*/
package com.corejava.c08_exceptions;

class MyException extends Exception
{
    MyException(String msg)
    {
        super(msg);
    }
}
public class ThrowException 
{
    public static void main(String args[])
    {
        int i = 0; 
        int j =0 ;
        try
        {
            j = 18/i; // -> arithmetic exception
            if(j == 0)
            {
                throw new MyException("Cannot divide by zero"); // throw our own exception explicitly
            }
            else if(i == 0)
            {
                throw new ArithmeticException("Cannot divide by zero"); // throw exception explicitly
            }
            
        }
        catch(ArithmeticException e) // we handle exception using catch block and print the message
        {
            j = 18/1;
            System.out.println("This is default value of j: "+ e);
        }
        catch(Exception e)
        {
            System.out.println("Something went wrong");
        }
        System.out.println(j);
        System.out.println("Bye");
    }
}
