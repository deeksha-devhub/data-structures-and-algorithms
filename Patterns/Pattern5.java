
import java.util.Scanner;

class Pattern5 {
    public void pattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

class Pattern5Test {
    public static void main(String[] args) {
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern5 p = new Pattern5();
        p.pattern(N);
        sc.close();
    }

}

