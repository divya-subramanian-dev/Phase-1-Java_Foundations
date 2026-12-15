package com.corejava.c09_threads;
public class LambaExpressionThread 
{
    public static void main(String args[])
    {
        Runnable obj1 = ()  ->
        { 
            for(int i=0; i<50; i++)
            {
                System.out.println("Hii Dudu");
                try{ Thread.sleep(10);}
                catch(InterruptedException e) { e.printStackTrace();}
            }
        };
        Runnable obj2 = ()  ->
        { 
            for(int i=0; i<50; i++)
            {
                System.out.println("Hello Bubu");
                try{ Thread.sleep(10);}
                catch(InterruptedException e) { e.printStackTrace();}
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}
