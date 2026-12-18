import java.util.Scanner;

class Pattern3 {
    public void pattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print((j+1)+" ");
            }
            System.out.println();
        }
    }
}

class Pattern3Test {
    public static void main(String[] args) {
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern3 p = new Pattern3();
        p.pattern(N);
        sc.close();
    }

}

