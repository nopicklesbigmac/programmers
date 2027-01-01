import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = (a % 10) * 100 + (a / 10 % 10) * 10 + a / 100;
        int y = (b % 10) * 100 + (b / 10 % 10) * 10 + b / 100;

        System.out.println(Math.max(x, y));
    }
}