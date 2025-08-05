public class arrayDuplicates {
    public static void duplicate(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]+" ");
                    break;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int arr[]={2,5,8,7,6,2,6};
        duplicate(arr);

        
    }
    
}
