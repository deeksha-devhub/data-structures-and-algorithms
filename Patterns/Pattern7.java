import java.util.Scanner;

class Pattern7 {
    public void pattern(int n) {
       for(int i=0; i<n; i++){
            for(int j=0; j<n-i-1; j++){
                System.out.print(" ");
            }
            for(int j=0; j<2*i-1; j++){
                System.out.print("*");
            }
            for(int j=0; j<n-i-1; j++){
                System.out.print(" ");
            }
        System.out.println();
       }
    }
}

class Pattern7Test {
    public static void main(String[] args) {
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern7 p = new Pattern7();
        p.pattern(N);
        sc.close();
    }

}
