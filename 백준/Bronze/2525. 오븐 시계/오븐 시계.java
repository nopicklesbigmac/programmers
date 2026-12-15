import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int total = a * 60 + b + c;

        int h = (total / 60) % 24;
        int m = total % 60;

        System.out.println(h + " " + m);
    }
}