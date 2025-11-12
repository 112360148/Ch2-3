package ch03;

public class p45 {
    public static void main(String[] args) {
        System.out.println("宣告car1");
        Car16 car1;
        car1 = new Car16();
        car1.setCar(1234, 20.5);

        System.out.println("宣告car2");
        Car16 car2;

        System.out.println("將car1指定給car2");
        car2 = car1;

        System.out.println("car1的內容是：");
        car1.show();

        System.out.println("car2的內容是：");
        car2.show();

        System.out.println("改變car1的內容。");
        car1.setCar(3456, 30.5);

        System.out.println("car1的內容是：");
        car1.show();

        System.out.println("car2的內容是：");
        car2.show();
    }
}

class Car16 {
    private int num;
    private double gas;

    public Car16() {
        num = 0;
        gas = 0.0;
        System.out.println("產生了車子。");
    }

    public void setCar(int n, double g) {
        num = n;
        gas = g;
        System.out.println("將車號設為 " + num + "，汽油量設為 " + gas);
    }

    public void show() {
        System.out.println("車號是 " + num);
        System.out.println("汽油量是 " + gas);
    }
}
