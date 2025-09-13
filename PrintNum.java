import java.util.Scanner;
class PrintNum {
    static int Print(int n, int i) {
        if (i > n)
            return 0;
        else {
            System.out.print(i + " "); 
            return Print(n, i + 1);
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintNum.Print(n, 1);
    }
}
