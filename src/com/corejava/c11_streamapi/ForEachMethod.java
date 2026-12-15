package com.corejava.c11_streamapi;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ForEachMethod
{
    public static void main(String args[])
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,6,3);
        
        System.out.println("For loop:");
        for(int i=0;i<nums.size();i++)
        {
            System.out.println(nums.get(i));
        }
   
        System.out.println("Enhanced For loop:");
        for(int n : nums)
        {
            System.out.println(n);
        }

        System.out.println("For Each loop:");
        nums.forEach(n -> System.out.println(n));

        System.out.println("Internal Work of For Each Loop:");
        Consumer<Integer> cos = new Consumer<Integer>() {
            public void accept(Integer n) 
            {
                System.out.println(n);
            }
        };
        nums.forEach(cos);
        System.out.println("Lambda Expression of Consumer Interface:");
        //Consumer<Integer> cos = n -> System.out.println(n);
        nums.forEach(n -> System.out.println(n));
    }
}