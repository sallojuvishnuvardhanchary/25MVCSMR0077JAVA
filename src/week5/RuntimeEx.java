package week5;
class Dad{
    void laddu(){
        System.out.println("Dad Won");
    }

}
class Son extends Dad{
    void laddu(){
        System.out.println("Son Won");
    }
    void Chain(){
        System.out.println("Gold chain");
    }
}
public class RuntimeEx {
    public static void main(String[] args) {
        Dad obj1=new Dad();
        Son obj2=new Son();
        Dad obj=new Son();
        obj.laddu();
        obj2.Chain();

    }
}

/*
Dad obj=new Son();
reference   Actual object

 */