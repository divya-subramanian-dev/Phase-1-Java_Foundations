/* 
ANNOTATIONS:-
- It simply means supplements to the compiler or runtime or called it as Metadata
- when write a code sometimes want to interact with a compiler by saying somethings
- Saying extra information to the compiler that didnt change anything in logic

USE OF ANNOTATIONS:-
- incase we do logic problem like below use different method names compiler not override method right but
  our purpose is to override method so we use annotations to show compiler error in that case
Ex:
class Annot1
{
    public void showTheDataWhichBelongsToThisClass()
    {
        System.out.println("In Annot1 show");
    }
}
class Annot2 extends Annot1
{
    @Override   this shows compilation error as different method name
    public void showTheDataWhichBelongToThisClass()
    {
        System.out.println("In Annot2 show");
    }
}

TYPES OF ANNOTATIONS - use mostly in frameworks not in core java:-
CLASS LEVEL 
METHOD LEVEL
COMPILER LEVEL - after code compilation annotation removed
RUNTIME LEVEL - annotation works at runtime also

*/
package com.corejava.c06_advanced;

class Annot1
{
    public void showTheDataWhichBelongsToThisClass()
    {
        System.out.println("In Annot1 show");
    }
}
class Annot2 extends Annot1
{
    @Override 
    public void showTheDataWhichBelongsToThisClass()
    {
        System.out.println("In Annot2 show");
    }
}
public class Annotations
{
    public static void main(String args[])
    {
        Annot2 obj = new Annot2();
        obj.showTheDataWhichBelongsToThisClass();
    }
}