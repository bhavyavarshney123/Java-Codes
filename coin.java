public class coin {
    public static int coin(int[] coins, int n, int amount) {
        if (amount == 0) {
            return 1; // One way to make zero amount
        }
        if (amount < 0 || n <= 0) {
            return 0; // No way to make negative amount or no coins left
        }
        
        // Include the coin at index n-1 or exclude it
        return coin(coins, n - 1, amount) + coin(coins, n, amount - coins[n - 1]);
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 3};
        int amount = 4;
        int n = coins.length;
        System.out.println("Number of ways to make change: " + coin(coins, n, amount));
    }
    
}
