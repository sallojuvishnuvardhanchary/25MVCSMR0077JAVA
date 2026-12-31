package week6;
abstract class teja{
    abstract void engine();
}
class venkat extends teja{
    @Override
    void engine() {
        System.out.println("i know how engine works");
    }
}
public class AbstractionEx {
    public static void main(String[] args) {
        teja obj=new venkat();
        obj.engine();
    }
}
/*
Abstraction - 2 types
abstract class
interface
hiding implementation, showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
------------------------------------------------------------------------------------------------------------------
abstarct class

can have instant variables
contain constructor
supports only single inheritence
uses extends keyword
can have abstract or concreate methods
instace & static variable
cannot create object
--------------------------------------------------------------------------------------
interface

only public static final variable
no constructor
supports multiple inheritance
uses implements keyword
can have abstract & private,default,static methods
constance only
cannot create object

 */