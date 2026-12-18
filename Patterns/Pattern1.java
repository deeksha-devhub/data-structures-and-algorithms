import java.util.Scanner;

class Pattern1{
    public void pattern(int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
class Pattern1Test{
    public static void main(String[] args){
        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Pattern1 p = new Pattern1();
        p.pattern(N);
        sc.close();
    }
    
}