/*
RACE CONDITION:-
if I have one bank account but with two debit cards ok,one with me another one with my dad ok
In my bank account have 10000 ruppes only, In case my dad and me debit the 7k and 7k at same time same second in my bank account 
7k+7k = 14k but only balance is 10k ,this is called race condition

MUTATION:-
mutation means changable , string is immutable but primitive type ,object type are changable right
so when two threads works with same mutatable variable or method in that time there is possiblity for race condition

Example:-
I have 2 threads and have one increment method to increment the count variable ok 
If both thread starts to increment the count value 
count = count + 1 (here get the prev count value then increment by 1 then store it in count again right )
0 + 1 = 1 (t1) - t1 get count value inc by 1 store it in count 
1 + 1 = 2 (t2) - t2 get count value inc by 1 store it in count 
2 + 1 = 3 (t1) - t3 get count value inc by 1 store it in count 
3 + 1 = 4 (t1,t2) - t1 and t2 both get prev count value at same time inc by 1 store it in count 
here increment is done only once not twice so we at final we didnt get the exact count value as output
because here missing inc in some loops because of race condition by threads

SYNCHRONIZED:-
this keyword is used in method declaration to avoid race condition
at same time only one thread execute the increment method 
it avoid race condition in between threads
we get exact count output at final

JOIN:-
-> join method is used to wait the main method until thread 1 and thread 2 get complete their task then both thread join 
   display count result
        t1                          main                         t2
count++ - 1000 times         count-print value           count++ - 1000 times 
NOTE:- 
now t1 do inc 100 times and t2 do inc 1000 times and main method thinks my only wrks is to print count value so before completely 
full increment by thread 1 and 2 itseld main collect count value display it wrongly so in this case use join() tell main to wait 
untill t1 and t2 finish their task then collect count to display
        t1                          main                         t2
count++ - 1000 times                 |                   count++ - 1000 times 
          |                          |                            |
          |                          |                            |
          ------------------  count-print value ------------------   
          
NOTE:-
Thread execution is not predictable sometimes works correctly, sometimes works unexpectely 
this is not in out hand , this is handled by scheduler 
*/
package com.corejava.c09_threads;

class Counter
{
    int count;
    public synchronized void increment()
    {
        count++;
    }
}
public class Synchronized 
{
    public static void main(String args[]) throws InterruptedException
    {
        Counter coun = new Counter();

        Runnable obj1 = ()  ->
        { 
            for(int i=1; i<5000; i++)
            {
                coun.increment();
            }
        };
        Runnable obj2 = ()  ->
        { 
            for(int i=1; i<5000; i++)
            {
                coun.increment();   
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total count value after 2 threads increment(expected 10000) : " + coun.count);
    }
}
