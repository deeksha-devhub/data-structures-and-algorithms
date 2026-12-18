import java.util.Scanner;

class Pattern2 {
    public void pattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

class Pattern2Test {
    public static void main(String[] args) {
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern2 p = new Pattern2();
        p.pattern(N);
        sc.close();
    }

}
