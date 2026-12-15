/*
SCHEDULER:-
-> In cpu , we have 6 core means at same time only possible to execute 6 threads , if we have 8 threads 1st execute 6 then remaining 2 threads get execute so
   time is assigned by scheduler ok 
SET PRIORITY:_
-> we suggest the priority if thread to scheduler but it only suggestion not order the scheduler to do this
-> priority is 1 to 10 ,10 - max priority , 1 - min priority , 5 - norm priority
-> also assign constant like Thread.MAXPRIORITY,Thread.MINPRIORITY,Thread.NORMPRIORITY
GET PRIORITY:-
-> it return priority of that given thread

NOTE:-
Eventhough we assign max priority to thread 2 , not print hello 1st then hii because we only give suggesion to scheduler not said to follow that 
*/
package com.corejava.c09_threads;
class mobile3 extends Thread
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
class mobile4 extends Thread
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
public class ThreadPriority 
{
    public static void main(String args[])
    {
        mobile3 obj3 = new mobile3();
        mobile4 obj4 = new mobile4();
        
        System.out.println(obj4.getPriority()); // scheduler asign "5" that is normal priority

        obj4.setPriority(9); // assign 9 max priorty to thread 2 
        obj3.setPriority(Thread.NORM_PRIORITY); // assign normal priority that is 5 to thread 1 

        obj3.start();
        obj4.start();
    }
}
