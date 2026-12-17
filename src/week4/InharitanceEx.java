package week4;
class Father{
    int height(){
        return 6;

    }

}
class Child extends Father{
    int height(){
        return 7;

    }

}
public class InharitanceEx {
    public static void main(String[] args) {
        Child obj=new Child();
        System.out.println(obj.height());

    }
}

/*
Inheritance
acquring properties and methods from1 class to another class
total 5
single
multiple
hierachial
java doesn't support multiple and hybrid

 */
