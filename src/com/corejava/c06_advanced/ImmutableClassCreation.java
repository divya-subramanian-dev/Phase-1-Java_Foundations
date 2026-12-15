/*
 IMMUTABLE CLASS
 ---------------
 An Immutable Class is a class whose object's state cannot be changed after creation.

 Rules:
 1. Make the class final.
 2. Make all fields private final.
 3. Initialize fields through constructor.
 4. Do not provide setter methods.
 5. Provide only getter methods.
 6. if need mutable fileds

 Examples:
 String
 Integer
 Long
 LocalDate

 Advantages:
 • Thread-safe
 • Secure
 • Easy to cache
 • Easy to use as HashMap keys
*/
package com.corejava.c06_advanced;

import java.util.Date;
final class BankAccount
{
    private final String accountNumber;
    private final double balance;
    private final Date dateopened; //mutable field

    public BankAccount(String accountNumber, double balance,Date dateopened) 
    {
        super();
        this.accountNumber = accountNumber;
        this.balance = balance;
        //deeply copied - create new object do chnages in that not directly change in variable
        this.dateopened = new Date(dateopened.getTime());
        // if not use deep copy then modify in origianl fields
        //this.dateopened = dateopened;
    }

    public String getAccountNumber() 
    {
        return accountNumber;
    }

    public double getBalance() 
    {
        return balance;
    }      

    public Date getDateOpened() 
    {
        return dateopened;
    }    

}
public class ImmutableClassCreation 
{
    public static void main(String args[])
    {
        Date date = new Date();
        BankAccount bank = new BankAccount("9876345678" , 5000, date);

        //Access fileds using getter method
        System.out.println("Account Number: " + bank.getAccountNumber());
        System.out.println("Balance: " + bank.getBalance());
        System.out.println("Account opened Date : " + bank.getDateOpened());

        //going to modify existing date- didnt modify in origianl filed(deep copied)
        date.setTime(date.getTime() + 30000L);
        System.out.println("Updated Date: " + bank.getDateOpened());
    }
}
