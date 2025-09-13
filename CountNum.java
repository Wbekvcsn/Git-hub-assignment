import java.util.Scanner;
class CountNum{
    static int Count(int n,int i){
        if(n==0)
            return i;
        else
            return(Count(n/10,i+1));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n;
        n=sc.nextInt();
        int result=CountNum.Count(n,0);
        System.out.println(result);


    }
}