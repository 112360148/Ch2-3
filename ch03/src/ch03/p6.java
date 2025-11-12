package ch03;

public class p6 {
    public static void main(String[] args) {
        CarData car1;           // 宣告 Car 類別的變數
        car1 = new CarData();   // 建立新的 Car 物件

        car1.num = 1234;    // 指定車號
        car1.gas = 20.5;    // 指定汽油量

        System.out.println("車號是 " + car1.num);
        System.out.println("汽油量是 " + car1.gas);
    }

}
// Car 類別
class CarData {
    int num;        // 車號
    double gas;     // 汽油量
}

