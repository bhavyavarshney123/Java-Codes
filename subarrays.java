//continuos part of array.
// n size array mei n*n+1 by 2 size ke subarrays hote hai.
public class subarrays {
    public static void printSub(int arr[]){
        for(int i=0;i<arr.length;i++){
            //int start=i;
            for (int j=i;j<arr.length;j++){
               // int end=j;
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        printSub(arr);


        
    }
    
}
