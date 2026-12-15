/*
SLEEP:
-> we said scheduler to wait for millisecond then execute after that inthat time execute thread 2 
NOTE:-
now see corrrectly comes hiii hello hii hello but in some places we can also see 2 hellos at same time 
see we only give suggestion and wait for 10ms but eventhough somewtimes it happens
*/
package com.corejava.c09_threads;

class mobile5 extends Thread
{
    public void run()
    {
        for(int i=0; i<50; i++)
        {
            System.out.println("Hii Dudu");
            try{ Thread.sleep(10);}
            catch(InterruptedException e) { e.printStackTrace();}
        }
    }
}
class mobile6 extends Thread
{
    public void run()
    {
        for(int i=0; i<50; i++)
        {
            System.out.println("Hello Bubu");
            try{ Thread.sleep(10);}
            catch(InterruptedException e) { e.printStackTrace();}
        }
    }
}
public class ThreadSleep 
{
    public static void main(String args[])
    {
        mobile5 obj5 = new mobile5();
        mobile6 obj6 = new mobile6();
        
        System.out.println(obj6.getPriority()); // scheduler asign "5" that is normal priority

        obj6.setPriority(9); // assign 9 max priorty to thread 2 
        obj5.setPriority(Thread.NORM_PRIORITY); // assign normal priority that is 5 to thread 1 

        obj5.start();
        obj6.start();
    }
}
