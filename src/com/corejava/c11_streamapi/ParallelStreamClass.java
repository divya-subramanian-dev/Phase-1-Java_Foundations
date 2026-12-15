// parallelStream used is have more threads , it works faster than stream()
package com.corejava.c11_streamapi;

import java.util.*;
public class ParallelStreamClass 
{
    public static void main(String args[])
    {
        int size =10000;
        List<Integer> num = new ArrayList<Integer>(size);
        Random ran = new Random();
        for(int i=0;i<=size;i++)
        {
            num.add(ran.nextInt());
        }
        
        System.out.println("Stream Method");
        long startseq = System.currentTimeMillis();
        int sum1 = num.stream()
                        .filter(n-> n%2==0)
                        .map( n-> 
                            {
                                try{Thread.sleep(1);}
                                catch(Exception e){e.printStackTrace();}
                                return n*2;
                            })
                        .mapToInt(n -> n)
                        .sum();
        long endseq = System.currentTimeMillis();
        System.out.println("Sum of even number: " + sum1);

        long startpara = System.currentTimeMillis();
        int sum2 = num.parallelStream()
                        .filter(n-> n%2==0)
                        .map( n-> 
                            {
                                try{Thread.sleep(1);}
                                catch(Exception e){e.printStackTrace();}
                                return n*2;
                            })
                        .mapToInt(n -> n)
                        .sum();
        long endpara = System.currentTimeMillis();
        System.out.println("Sum of even number: " + sum2);
        System.out.println("Time of exec of Stream: " + (endseq-startseq));
        System.out.println("Time of exec of parallelStream: " + (endpara-startpara));
    }
}
