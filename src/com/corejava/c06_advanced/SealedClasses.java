/*
Abstract class used to allow other class to inherit and overiride abstract methods to write implementation
final class is use to restriction other class from inheritance
sealed class is use to allow only particular class to inherit not allow other classes which not have permission

Sealed class:-
-> class that extends sealed class should be final or sealed or non-sealed
-> final - extends class not allow other class to inherit
-> sealed - extended class allow particular class to inherit
-> non-sealed - extended class allow all other class to inherit
-> sealed class also allow to extends any other class
-> interface also allow to use sealed keyword
-> extended interface must be sealed or non-selead
-> interface should not be final
*/
package com.corejava.c06_advanced;

sealed class College permits Staff,Students,CEO
{

}
final class Staff extends College
{

}
non-sealed class Students extends College
{

}
sealed class CEO extends College permits Principal
{
}
final class Principal extends CEO
{

}
sealed interface shopkeeper permits customer
{

}
non-sealed interface customer extends shopkeeper
{

}
public class SealedClasses 
{
    public static void main(String args[])
    {
        
    }
}
