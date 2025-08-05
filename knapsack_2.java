public class knapsack_2 {
    static int[][] dp; // Memoization table

    public static int knapsack(int wt[], int val[], int W, int N) {
        // Base Case
        if (N == 0 || W == 0)
            return 0;

        // Check memoization table
        if (dp[N][W] != -1)
            return dp[N][W];

        // Choice Diagram
        if (wt[N - 1] > W) {
            dp[N][W] = knapsack(wt, val, W, N - 1);
        } else {
            int include = val[N - 1] + knapsack(wt, val, W - wt[N - 1], N - 1);
            int exclude = knapsack(wt, val, W, N - 1);
            dp[N][W] = Math.max(include, exclude);
        }

        return dp[N][W];
    }

    public static void main(String[] args) {
        int wt[] = {1, 3, 4, 5};
        int val[] = {1, 4, 5, 7};
        int W = 7;
        int N = wt.length;

        dp = new int[N + 1][W + 1];
        // Initialize dp array with -1
        for (int i = 0; i <= N; i++)
            for (int j = 0; j <= W; j++)
                dp[i][j] = -1;

        int maxProfit = knapsack(wt, val, W, N);
        System.out.println("Maximum value in knapsack: " + maxProfit);
    }
}
