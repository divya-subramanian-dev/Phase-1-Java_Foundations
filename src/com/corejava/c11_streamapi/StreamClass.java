// NOTE : Stream is not allowed to reuse
// Stream has lot of methods to use - it it short hand methods
package com.corejava.c11_streamapi;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.function.Function;

public class StreamClass 
{
    /**
     * @param args
     */
    public static void main(String args[])
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,6,3);

        System.out.println("For loop method:");
        int sum1 = 0;
        for(int i=0; i<nums.size(); i++)
        {
            if(nums.get(i)%2 == 0)
            {
                sum1 = sum1 + nums.get(i)*2;
            }
        }
        System.out.println("Sum of even numbers : " + sum1);

        System.out.println("Stream Method:");
        Stream<Integer> s1 = nums.stream(); // returns stream
        Stream<Integer> s2 = s1.filter(n -> n%2==0);  // returns stream
        Stream<Integer> s3 = s2.map(n -> n*2);  // returns stream
        int sum2 = s3.reduce(0,(c,e) -> c+e); // returns int 
        System.out.println("Sum of even numbers : " + sum2);
        System.out.println("Try to reuse stream : " + s3); // not allow to reuse stream

        System.out.println("Stream Method - sum() method:");
        int sum3 = nums.stream()
                        .filter(n-> n%2==0)
                        .map(n -> n*2)
                        .mapToInt(n -> n)
                        .sum();
        System.out.println("Sum of even numbers : " + sum3);

        System.out.println("Stream Method - sorted) method:");
        List<Integer> sorted = nums.stream()
                         .sorted() // return stream 
                         .toList();
        System.out.println("Sorting of all nums : " + sorted);

        System.out.println("Internal Work of filter:");
        // Predicate<Integer> p = new Predicate<>()
        // {
        //     public boolean test(Integer n) {
        //         if(n%2==0)
        //             return true;
        //         else
        //            return false;
        //     }
        // };
        Predicate<Integer> p = n -> n%2==0;      // lambda expression
        // Function<Integer,Integer> m = new Function<>() {
        //     public Integer apply(Integer n) {   
        //         return n*2;
        //     }  
        // };
        Function<Integer,Integer> m = n -> n*2; // lambda expression
        // reduce have more implementation so 0 is carry , (c,e) is c is carry e is element do add 2 elements 
        int sum4 = nums.stream()
                        .filter(p)
                        .map(m)
                        .reduce(0,(c,e) -> c+e);
        System.out.println("Sum of even numbers : " + sum4);
    }
}
