class MaxArr{
    static int findMax(int[] arr, int n){
        if(n==1){
            return arr[n-1];
        }
        int max=  findMax(arr,n-1);
        if(arr[n-1]>max){
            return arr[n-1];
        }
        else{
            return max;
        }
    }
    public static void main(String[] args){
        int[] arr={1,7,3,8,7,65,75,};
        System.out.println(findMax(arr,arr.length));

    }
}