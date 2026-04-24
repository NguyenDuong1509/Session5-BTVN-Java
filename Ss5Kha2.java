import java.util.Scanner;

public class Ss5Kha2 {
    public static void main(String[] args) {

        int time = 20000;

        double time1 = System.currentTimeMillis();
        String name = "Hello";
        for(int i = 0; i < time; i++){
            name += " World";
        }
        double time2 = System.currentTimeMillis();

        double time3 = System.currentTimeMillis();
        StringBuilder st = new StringBuilder("Hello");
        for (int i = 0; i< time;i++) {
            st.append("World");
        }
        double time4 = System.currentTimeMillis();

        double time5 = System.currentTimeMillis();
        StringBuffer str = new StringBuffer("Hello");
        for (int i = 0; i < time;i++) {
            str.append("World");
        }
        double time6 =System.currentTimeMillis();

        System.out.println("Thời gian thực hiện với String:"+(time2-time1)+"ms");
        System.out.println("Thời gian thực hiện với StringBuilder:"+(time4-time3)+"ms");
        System.out.println("Thời gian thực hiện với StringBuffer:"+(time6-time5)+"ms");

    }
}
