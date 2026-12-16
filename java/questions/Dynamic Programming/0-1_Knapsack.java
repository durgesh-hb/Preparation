package questions.Dynamic Programming;

import java.util.Arrays;

public class 0-1_Knapsack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] wt = {1, 2, 3};
	    int[] val = {10, 20, 30};

	    int W = 4;
	    int n = wt.length;
	    
	    
	    int[][] dp = new int[n+1][W+1];
//	    for (int i = 0; i <= n; i++) {
//	        Arrays.fill(dp[i], -1);
//	    }

	    System.out.println(KnapsackWithtabulation(wt, val, W, n, dp));
		
	}
	
	public static int knapsack(int[] weight, int[] val, int w, int n) {
		//Recursion
		
		if(n == 0 || w ==0) {
			return 0;
		}
		// if current weight is greater then capacity bag weight then skip
		if(weight[n-1] > w) {
			return knapsack(weight, val, w, n-1);
		}
		
		// take current value and reduce the bag weight
		int take = val[n-1] + knapsack(weight, val, w - weight[n-1], n-1);
		// skip and move next previous
		int skip = knapsack(weight, val, w, n-1);
		
		return Math.max(take, skip);
		
	}
	
	  public static int KnapsackWithmemoization(int[] weight, int[] val, int w, int n, int[][] dp){
	        //Top-Down DP
	        if(w == 0 || n == 0){
	            return 0;
	        }
	        // if already calculated then reuse it
	        if(dp[n][w] != -1){
	            return dp[n][w];
	        }
	        
	        if(weight[n-1] > w){
	            return dp[n][w] = KnapsackWithmemoization(weight, val ,w, n-1, dp);
	        }
	        
	        int take = val[n-1] + KnapsackWithmemoization(weight, val, w - weight[n-1], n-1, dp);
	        int skip = KnapsackWithmemoization(weight, val, w, n-1, dp);
	        
	        return dp[n][w] = Math.max(take, skip);
	        
	    }
	  
	  public static int KnapsackWithtabulation(int[] weight, int[] val, int w, int n, int[][] dp){
	        //Bottom-Up Tabulation
	       
	        // i -> each items
	        for (int i = 1; i <= n; i++) {
	        	// j -> bag capacity
	            for (int j = 1; j <= w; j++) {

	                // If current item fits
	                if (weight[i - 1] <= j) {

	                    int take = val[i - 1] + dp[i - 1][j - weight[i - 1]];
	                    
	                    // copy the same column previous row 
	                    int skip = dp[i - 1][j];

	                    dp[i][j] = Math.max(take, skip);

	                } else {
	                    dp[i][j] = dp[i - 1][j];
	                }
	            }
	        
	        }
	        return dp[n][w];
	  }
	  
}
