package ch02;

public class p41 {
	public static void main(String[] args) {
        int[] test;             // 宣告整數陣列變數
        test = new int[5];      // 配置記憶體空間（可存放 5 個整數）

        test[0] = 80;
        test[1] = 60;
        test[2] = 22;
        test[3] = 50;
        test[4] = 75;
        
        test[10]=75;

        for (int i = 0; i < 5; i++) {
            System.out.println("第 " + (i + 1) + " 個人的分數是 " + test[i] + " 分");
        }
    }
}
