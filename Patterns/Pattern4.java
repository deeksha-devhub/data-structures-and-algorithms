import java.util.Scanner;

class Pattern4 {
    public void pattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print((i+1)+" ");
            }
            System.out.println();
        }
    }
}

class Pattern4Test {
    public static void main(String[] args) {
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern4 p = new Pattern4();
        p.pattern(N);
        sc.close();
    }

}

