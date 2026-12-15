/*
LAMBDA EXPRESSION:-
-> it only works with functional interface because this type only have one method so we create lambda expression without name of method 
-> it reduce code lines
-> by removing "new interfacename" remove method declaration "public void show()" 
   write code in single line if have single statement
    EX 1: -> multiple statement
    funcA obj = ()->
    {
        System.out.println("In A show");
        System.out.println("In B show");
    };
    EX 2: -> single statement
    funcA obj = () -> System.out.println("In A show");
    EX 3: -> pass parameter to lambda expression like pass arg to methods
    lambda obj = (int i) -> System.out.println("In show" + i);
    EX 4: -> no need to pass arg with datatype becuase already it know 
    lambda obj = (i) -> System.out.println("In show" + i);
    Ex 5: when have single stmt that is return , no need to use return keyword
    lambda obj = (i,j) -> i + j;
-> We can also pass lambda expression as argument to method , we seen it in collections
*/
package com.corejava.c07_functional;

@FunctionalInterface 
interface lambda
{
    int add(int i,int j);
}
public class LambdaExpression 
{
    public static void main(String args[])
    {
        lambda obj = (i,j) -> i + j;
        int result = obj.add(5,4);
        System.out.println("Addition = " + result);
    }
}
