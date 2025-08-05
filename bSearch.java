public class bSearch {
    public static int binarySearch(int numbers[],int key){
        int start=0;
        int end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]<key){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int numbers[]={2,4,6,8,8,12,14};
        int key=8;
        System.out.println("The key is found at index :"+binarySearch(numbers, key));
        
    }
    
}
//time comlexity O(logn)
//linear search ki O(n) thi.
//n>logn base 2