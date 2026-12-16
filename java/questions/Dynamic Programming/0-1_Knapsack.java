package questions.Dynamic Programming;

public class 0-1_Knapsack {

    public static int knapsack(int[] weight, int[] val, int w, int n) {
		
		
		if(n == 0 || w ==0) {
			return 0;
		}
		// if current weight is greater then capacity bag weight then skip
		if(weight[n-1] > w) {
			return knapsack(weight, val, w, n-1);
		}
		
		// take current value and reduce the bag weight
		int take = val[n-1] + knapsack(weight, val, w - val[n-1], n-1);
		// skip and move next previous
		int skip = knapsack(weight, val, w, n-1);
		
		return Math.max(take, skip);
		
	}
    
}
