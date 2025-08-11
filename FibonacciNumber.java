class FibonacciNumber{
    public static void main(String[] args){
        Solution sol=new Solution();
        int n=5;
        System.out.println(sol.fib(n));
    }
}
class Solution{
    public int fib(int n){
        if(n==0) return 0;
        if(n==1) return 1;
        int a=0,b=1,temp=0;
        for(int i=0;i<n;i++){
            temp=a+b;
            a=b;
            b=temp;
        }
        return temp;
    }
}