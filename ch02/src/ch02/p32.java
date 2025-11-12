package ch02;
import java.io.*;
public class p32 {
	 public static void main(String[] args) throws IOException {
	        System.out.println("請問要重複幾次處理結果迴圈呢？(1～10)");
	        
	        BufferedReader br = 
	            new BufferedReader(new InputStreamReader(System.in));

	        String str = br.readLine();
	        int res = Integer.parseInt(str);

	        for (int i = 1; i <= 10; i++) {
	            System.out.println("第 " + i + " 次的處理。");
	            if (i == res)
	                break;   // 當 i 等於使用者輸入的次數時，中斷迴圈
	        }
	    }
}
