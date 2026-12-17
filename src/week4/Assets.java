package week4;
class Raju{
    int asset(){
        return 50000;
    }
}
class Sai extends Raju{
    int asset(){
        return 600000;
    }
}

public class Assets {
    public static void main(String[] args) {
        Raju obj=new Raju();
        System.out.println(obj.asset());
        Sai obj1=new Sai();
        System.out.println(obj.asset());

    }
}
