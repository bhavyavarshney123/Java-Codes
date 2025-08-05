import java.util.*;

class balancedArray {
    // Function to find the minimum value required to balance the array.
    public int minValueToBalance(List<Integer> arr) {
        int mid = arr.size() / 2;
        int sum1 = 0;
        int sum2 = 0;
        int result = 0;
        for (int i = 0; i < mid; i++) {
            sum1 += arr.get(i);
        }
        for (int j = mid; j < arr.size(); j++) {
            sum2 += arr.get(j);
        }
        result = Math.abs(sum1 - sum2);
        return result;
    }

    public static void main(String[] args) {
        balancedArray solution = new balancedArray();
        List<Integer> arr = Arrays.asList(1, 2, 1, 2, 1, 3);
        int result = solution.minValueToBalance(arr);
        System.out.println("Minimum value required to balance the array: " + result);
    }
}