package week5;

class Sherni {
    void eatingGame() {
        System.out.println("Sherni Won");
    }
}

class PuliBidda extends Sherni {
    @Override
    void eatingGame() {
        System.out.println("Pulibidda Won");
    }

    class PuliChinaBidda extends PuliBidda {
        @Override
        void eatingGame() {
            System.out.println("PuliChinnabidda Won");
        }
    }
}

public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj = new PuliBidda();
        Sherni obj1 = new PuliBidda().new PuliChinaBidda();

        obj.eatingGame();
        obj1.eatingGame();
    }
}