import java.util.Random;
import java.util.Scanner;

public class Ss5Gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = sc.nextInt();

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random rand = new Random();
        String result = "";

        for (int i = 0; i < n; i++) {
            int index = rand.nextInt(chars.length());
            result += chars.charAt(index); // nối ký tự
        }

        System.out.println("Chuỗi: " + result);
    }
}

