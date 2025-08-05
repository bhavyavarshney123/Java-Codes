public class fibonacci_2 {
    public static int fibonacci(int n, int[] arr) {
        if(n==0||n==1){
            return n;
        }
        if (arr[n]!=-1){
            return arr[n];
        }
        else {
            arr[n] = fibonacci(n-1, arr) + fibonacci(n-2, arr);
            return arr[n];
        }

    }
    public static void main(String[] args) {
        int count = 10; 
        int[] arr = new int[count + 1];
        for (int i = 0; i <= count; i++) {
            arr[i] = -1; 
        }
        for (int i = 0; i < count; i++) {
            System.out.print(fibonacci(i, arr) + " ");
        }
    }
    
}
