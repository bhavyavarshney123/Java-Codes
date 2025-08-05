public class fac {
    public static int  factorial(int n){
        int f=1;
        if(n==0||n==1){
            return 1;
        }
            for(int i=0;i<=n;i++){
                f=f*i;
            }
        return factorial(n-1) * n; // Recursive call
        
    }
    public static int binCoeff(int n,int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);  
        int fact_n_r = factorial(n - r);
        return fact_n / (fact_r * fact_n_r);
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println("The factorial of this number is " +factorial(n));
        System.out.println(binCoeff(5,2));
    }
    
}
