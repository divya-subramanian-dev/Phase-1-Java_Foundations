/*
CASE:-
class Tab  
class mobile extends Tab,Thread
{
}
When we want to extend both thread class and also some other parent class that is not possible because
multiple inheritance is not allowed in java so we use Runnable interface to implement
-> THis is other method to create thread
-> runnable interface is not thread class so it not have thread methods like start(),sleep so 
   we want to create 2 threads for runnable object then use thread methods
*/
package com.corejava.c09_threads;

class tablet1 implements Runnable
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
class tablet2 implements Runnable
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
public class RunnableInterface 
{
    public static void main(String args[])
    {
        Runnable obj1 = new tablet1();
        Runnable obj2 = new tablet2();

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}
