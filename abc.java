import java.util.Arrays;
import java.util.Scanner;

public class abc{
    public static void main(String[] args) {
        Scanner r=new Scanner(System.in);
        int n = r.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++) {
            a[i] = r.nextInt();
        }   
        int k=n-1;
        for(int i=0;i<n/2;i++){
            int t=a[i];
            a[i]=a[k];
            a[k]=t;
            k--;
        }
            System.out.println(Arrays.toString((a)));
    }
}