import java.util.*;
public class arrayStart {
    //call by referrence se update kardiye  
    
    //     public static void update(int marks[]){
    //         for(int i=0;i<marks.length;i++){
    //             marks[i]=marks[i]+1;
    //         }
    //     }
    
    // public static void main(String[] args) {
    //     int marks[]={85, 90, 78};
    //     update(marks);
    //     for(int i=0;i<marks.length;i++){
    //         System.out.print(marks[i]+" ");
    //     }
    //     System.out.println();
         
    // }
    // public static int linearSearch(int arr[],int key){
    //     for(int i=0;i<=arr.length;i++){
    //         if(arr[i]==key){
    //             return i;
    //         }
    //     }
    //     return -1;

    // }
    // public static void main(String[] args) {
    //     int arr[]={2,4,6,8,10,12,14,18};
    //     int key=10;
    //     int index=linearSearch(arr,key);
    //     if(index==-1){
    //         System.out.println("not found");

    //     }else{
    //         System.out.println("found at index " +index);
    //     }
        
    // }
    public static int largestElement(int arr[]){
        int largest=Integer.MIN_VALUE;//-infinity
        for(int i=0;i<arr.length;i++){
            if(largest<arr[i]){
                largest=arr[i];
            }
        }
        return largest;

    }
    public static int smallest(int arr[]){
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        return smallest;
    }
    


    public static void main(String[] args) {
        int arr[]={2,5,6,8,7,4};
        System.out.println("largest value is " + largestElement(arr));
        System.out.println("The smallest number is :"+ smallest(arr));
        
    }
    
}
