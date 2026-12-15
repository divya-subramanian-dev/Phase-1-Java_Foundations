/*
SYSTEM.OUT.PRINTLN();
-> println is from printstream class 
-> printstramclass object is created as out 
-> object is created as static inside System class 
-> Call the static object using class name like System.out.println();

SYSTEM.IN.READ();
-> same as println have read method object created inside system class 
-> read() method returns only int value
-> it return as ASCII number not as entered value
-> if want actual value do num -48 but this not wrks for big number i.e., above 48
-> only return single value at once then in newline return next value ex: if entered value is 55 it return as 5 then in newline 5 

BUFFEREDREADER CLASS:-
-> it reads all type of values and also return actual value given by user
-> it needs INPUTSTREAMREADER object to read data
-> inputstreamreader need SYSYEM.IN class to return in console (where ever want to write given here example files)
-> bufferedreader used to read in resources such as files 
-> if open file must need to close it (if not close it not show error) but good to close

SCANNER CLASS:-
-> above bufferedreader method of reading user input have more steps more line of code so scanner class is introduced later in java
-> create object for scanner class pass system.in input object to scanner as constructor
-> scanner class have lot of methods to read the user input specifically for all datatype ex - nextInt ,nextDOuble,nextFlout,NextLIne(string)
 */
package com.corejava.c01_basics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class UserInput 
{
    public static void main(String args[]) throws IOException 
    {
        System.out.println("Print message in console using system.out");
        System.out.println("============================================");
        System.out.println("Enter a number(return as ascii):");
        int num1 = System.in.read();
        System.out.println("Number is = " + (num1 - 48)); // handle ascii 
        while (System.in.available() > 0) 
        {
            System.in.read();
        }
        System.out.println("============================================");
        System.out.println("Enter a number(bufferedreader):");
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(in);
        int num2 =Integer.parseInt(bf.readLine()); // it return string convert to int by 
        System.out.println("Number is = " + num2);
        // bf.close();
        System.out.println("============================================");
        System.out.println("Enter a number(scannerclass):");
        Scanner sc = new Scanner(System.in);
        int num3 =  sc.nextInt();
        System.out.println("Number is = " + num3);
        bf.close();
        sc.close();
    }
}
