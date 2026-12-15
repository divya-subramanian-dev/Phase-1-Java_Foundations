/* 
Finally block:-
-> It executes irrespectively whether expection occurs or not
-> return something that want to print even ecxception occurs or not
-> Mainly used to close the resources EX: close the object of bufferedreader
-> catch block is optional
-> try block without catch block must have finally block
-> without catching the exception why need try block is - to close the resuources with finally block

TRY WITH RESOURCES:-
-> use only try block wothout catch and finally block 
-> inside try paranthesis create object of bufferedreader and pass inputstreamreader object 
-> used to close the object of bufferedreader automatically when try block ends
*/
package com.corejava.c08_exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Finally 
{
    public static void main(String args[]) throws NumberFormatException,IOException
    {
        //=============================== FORMAT 1 ===============================
        System.out.println("=================== TRY WITH FINALLY ===================="); 
        int num1 = 0;
        BufferedReader br1 = null;
        try
        {
            System.out.println("Enter the number: ");
            InputStreamReader in = new InputStreamReader(System.in);
            br1 = new BufferedReader(in);
            num1 = Integer.parseInt(br1.readLine());
            System.out.println("Entered Num is = " + num1);
        }
        finally
        {
             br1.close();
        }
        
       // =============================== FORMAT 2 ===============================
        int num2 = 0;
        System.out.println("=================== TRY WITH RESOURCES ===================="); 
        System.out.println("Enter the number: ");
        try(BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in)))
        {
            num2 = Integer.parseInt(br2.readLine());
            System.out.println("Entered Num is = " + num2);
        }
    }
}
