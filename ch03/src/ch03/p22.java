package ch03;

public class p22 {
    public static void main(String[] args) {
        Car10 car1;
        car1 = new Car10();

        car1.setNumGas(1234, 20.5);
        car1.show();

        System.out.println("嘗試將汽油量設為 -10。");
        car1.setNumGas(1234, -10.0);
        car1.show();
    }
}

class Car10 {
    private int num;
    private double gas;

    public void setNumGas(int n, double g) {
        if (g > 0 && g < 100) {
            num = n;
            gas = g;
            System.out.println("將車號設為 " + num + "，汽油量設為 " + gas);
        } else {
            System.out.println(g + " 是不正確的汽油量。");
        }
    }

    public void show() {
        System.out.println("車號是 " + num);
        System.out.println("汽油量是 " + gas);
    }
}

