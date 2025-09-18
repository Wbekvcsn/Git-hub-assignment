class Fibo{
    static int fibonac(int a,int b,int n) {
        if (n == 0) {

            return 0;
        }
        
        System.out.println(a);
        return fibonac(b, a + b, n - 1);
    }
    public static void main(String[] args){
        fibonac(0,1,6);
    }
}