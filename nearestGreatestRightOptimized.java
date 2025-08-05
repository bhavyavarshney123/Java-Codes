 import java.util.*;
// public class nearestGreatestRight {
//     public static void main(String[] args) {
//         int arr[]={1,3,2,4,5,6,7,8,9};
        
//        for(int i=0;i<arr.length-1;i++){
//           for(int j=i+1;j<arr.length;j++){
//             if(arr[j]>arr[i]){
//                 System.out.println("Nearest greatest right of "+arr[i]+" is "+arr[j]);
//                 break;
//             }  
//           }
//        }
        
//     }
    
// }
public class nearestGreatestRightOptimized {
    public static void main(String[] args) {
        int arr[]={1,3,2,4,5,6,7,8,9};
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[arr.length];
        
        for(int i=arr.length-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peek() <= arr[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i] = -1; // No greater element found
            } else {
                result[i] = stack.peek();
            }
            stack.push(arr[i]);
        }
        
        for(int i=0;i<result.length;i++){
            System.out.println("Nearest greatest right of " + arr[i] + " is " + (result[i] == -1 ? "None" : result[i]));
        }
    }
}