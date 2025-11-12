package ch03;

public class p7 {
    public static void main(String[] args) {
        CarData2 car1;           
        car1 = new CarData2();   

        car1.num = 1234;    
        car1.gas = 20.5;    
        
        CarData2 car2;          
        car2 = new CarData2();   

        car2.num = 2345;    
        car2.gas = 30.5;       
        
        System.out.println("車號1是 " + car1.num);
        System.out.println("汽油量是 " + car1.gas);
        System.out.println("車號2是 " + car2.num);
        System.out.println("汽油量是 " + car2.gas);
    }

}
// Car 類別
class CarData2 {
    int num;        // 車號
    double gas;     // 汽油量
}

