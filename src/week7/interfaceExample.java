package week7;
/*
concreate-full implementation
abstract-no implementation
 */
interface Flyable{
    void fly();
    default void eat(){
        System.out.println("i know how to eat");
    }

}
class Robo implements Flyable{
    @Override
    public void fly(){
        System.out.println("Robo can fly");
    }

}
class PakshiRaja implements Flyable{

    @Override
    public void fly() {
        System.out.println("pakshi raja can fly");
    }
}

public class interfaceExample {
    public static void main(String[] args) {
        Flyable obj1=new Robo();
        Flyable obj2=new PakshiRaja();
        obj1.fly();
        obj2.fly();

    }
}
