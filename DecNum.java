import java.util.Scanner;
class DecNum {
    static int Print(int n) {
        if (n==0)
            return 0;
        else {
            System.out.print(n + " ");
            return Print(n-1);
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DecNum.Print(n);
    }
}
