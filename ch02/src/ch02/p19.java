package ch02;
import java.io.*;

public class p19 {
	public static void main(String[] args) throws IOException {
        System.out.println("請問你是男生嗎？");
        System.out.println("請輸入 Y 或 N");

        BufferedReader br = 
            new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();     // 讀取使用者輸入字串
        char letter = str.charAt(0);    // 取出字串中的第一個字元

        if (letter == 'Y' || letter == 'y') {
            System.out.println("你是男生啊！");
        }
        else if (letter == 'N' || letter == 'n') {
            System.out.println("你是女生啊！");
        }
        else {
            System.out.println("請輸入 Y 或 N");
        }
    }

}
