package week7;
interface payment{
    void pay();
}
class UPI implements payment{

    @Override
    public void pay() {
        System.out.println("upi payment");
    }
}
class cash implements payment{

    @Override
    public void pay() {
        System.out.println("cash payment");
    }
}
public class interfaceExample2 {
    public static void main(String[] args) {
        payment obj=new UPI();
        payment obj1=new cash();
        obj.pay();
        obj1.pay();

    }
}
