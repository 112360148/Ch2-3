package ch03;

public class p17 {
    public static void main(String[] args) {
        Car8 car1 = new Car8();            
        car1.setNumGas(1234, 20.5);      

        int number = car1.getNum();      
        double gasoline = car1.getGas(); 

        System.out.println("確認車號為 " + number + "，汽油量為 " + gasoline);
    }
}


class Car8 {
    int num;    
    double gas;     

    int getNum() {
        System.out.println("正在回傳車號。");
        return num;
    }

    
    double getGas() {
        System.out.println("正在回傳汽油量。");
        return gas;
    }


    void setNumGas(int n, double g) {
        num = n;
        gas = g;
        System.out.println("將車號設為 " + num + "，汽油量設為 " + gas);
    }
}


