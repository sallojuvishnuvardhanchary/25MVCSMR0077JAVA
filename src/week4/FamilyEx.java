package week4;
class Ammamma{
    void chubby(){
        System.out.println("so cute");
    }

}
class Amma extends Ammamma{

}
class Son extends Amma{
    void engineer(){
        System.out.println("i am engineer");
    }

}

public class FamilyEx {
    public static void main(String[] args) {
//        Son obj=new Son();
//        obj.chubby();
//        obj.engineer();
        Ammamma obj=new Ammamma();
        obj.chubby();
    }
}
