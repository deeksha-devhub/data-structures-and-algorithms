import java.util.Scanner;

class Pattern6 {
    public void pattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <n-i+1; j++) {
                System.out.print((j+1)+" ");
            }
            System.out.println();
        }
    }
}

class Pattern6Test {
    public static void main(String[] args) {
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern6 p = new Pattern6();
        p.pattern(N);
        sc.close();
    }

}

