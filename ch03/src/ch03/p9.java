package ch03;

public class p9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Car3 car1;           // 宣告 Car 類別的變數
        car1 = new Car3();   // 建立新的 Car 物件

        car1.num = 1234;    // 指定車號
        car1.gas = 20.5;
	}

}

class Car3{
	
	int num;
	double gas;
	
	void show() {
		System.out.println("車號是"+this.num);
		System.out.println("汽油量是"+this.gas);
	}
}
