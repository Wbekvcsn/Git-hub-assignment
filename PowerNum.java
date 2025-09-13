import java.util.Scanner;
class PowerNum{
    static  int Power(int n,int x,int u){

        if(x==1)
            return n;
        else{
            n=n*u;
            return(Power(n,x-1,u));
        }

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n,s,c;
        n=sc.nextInt();
        s=sc.nextInt();
        c=n;
        int result=PowerNum.Power(n,s,c);
        System.out.println(result);



    }
}