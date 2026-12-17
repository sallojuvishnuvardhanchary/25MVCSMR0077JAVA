package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(5, 6));
        System.out.println(obj.add(5, 6, 1));

    }
}
/*
polymarphism: two types
compiletime polymarphism(method overloading)
runtime polyarphism(method overiding)

compileTime polymarphism
--------------------------
same class
method name should be same
return type should be same
no of parameters should be different

Runtime polymarphism
--------------------------
multiple class
method name should be same
return type should be same
no of parameters should be same


 */