/*
NOTE:
Evethough we create 2 threads to execute 2 task in one program/software parallely ,time of execution varies between 2 threads 
expected hii hello hii hello but it executes all hii 1st then execute all hello 
Actually now it writes parallely only but its not visible ,if increase print count it visible
*/
package com.corejava.c09_threads;

class mobile1 extends Thread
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
class mobile2 extends Thread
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
public class ThreadClass 
{
    public static void main(String args[])
    {
        mobile1 obj1 = new mobile1();
        mobile2 obj2 = new mobile2();
        
        System.out.println(obj2.getPriority()); // scheduler asign "5" that is normal priority

        obj2.setPriority(9); // assign 9 max priorty to thread 2 
        obj1.setPriority(Thread.NORM_PRIORITY); // assign normal priority that is 5 to thread 1 

        obj1.start();
        obj2.start();
    }
}

