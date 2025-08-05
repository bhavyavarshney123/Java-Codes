public class NewClass {
    public static void main(String[] args) {
        int[] arr={5,3,8,4,2};
        int target=4;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("Element found " +i);
                return;
            }
        }
        System.out.println("Elements not found in an array");

    }
}
