import java.util.Scanner;
class Sumn{
    static int findSum(int n){
        if(n==1)
            return (n);
        else
            return(n+findSum(n-1));
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n;
        n=sc.nextInt();
        int result=Sumn.findSum(n);
        System.out.println(result);

    }
}