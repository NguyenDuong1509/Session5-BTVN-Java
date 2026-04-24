import java.util.Scanner;
import java.util.regex.Pattern;

public class Ss5Kha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap dia chi email: ");
        String email = sc.nextLine().trim();

        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
        if (Pattern.matches(regex, email)) {
            System.out.println("Email hop le");
        } else {
            System.out.println("Email khong hop le");
        }
    }
}
