import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//        Integer a = 100;
//        System.out.println("hashcode in main: " + a.hashCode());
//        test(a);
//        System.out.println(a);

        String s1 = "nihad";
        String s2 = "nihad";
        String s3 = new String("nihad");
        String s4 = new String("nihad");
        System.out.println(s1.concat("a"));
//        System.out.println(s3);
    }


    public static void test(Integer a) {
        System.out.println("hashcode in test: " + a);
        a++;
    }
//    public static int totalMoney(int n) {
//        int totalAmount = 0;
//        int startAmount = 0;
//        for (int i = 1; i <= n; i++) {
//
//            totalAmount += ++startAmount;
//            if (i >= 7 && i % 7 == 0) {
//                startAmount = i / 7;
//            }
//
//        }
//        return totalAmount;
//
//    }


}
