import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean[] arr = new boolean[42];
        int count = 0;

        for (int i = 0; i < 10; i++) {
            int n = sc.nextInt();
            arr[n % 42] = true;
        }

        for (int i = 0; i < 42; i++) {
            if (arr[i]) {
                count++;
            }
        }

        System.out.println(count);
    }
}