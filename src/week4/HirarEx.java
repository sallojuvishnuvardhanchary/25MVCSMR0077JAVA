package week4;
class Mom{
    int  money(){
        return 10000;
    }

}
class Sister extends Mom{

}
class Bro extends Mom{

}

public class HirarEx {
    public static void main(String[] args) {
        Sister obj=new Sister();
        Bro obj1=new Bro();
        System.out.println(obj.money());
        System.out.println(obj1.money());

    }
}
