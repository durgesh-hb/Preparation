package questions.others.infi;

import java.util.Arrays;

public class coin_change {

    public static void main(String[] args) {
        
    }

    public int coinChange(int[] coins, int amount) {
        
        // initilized
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;

        // calculating dp table from 0 - amount
        for(int i=1; i<=amount; i++){
            for(int coin : coins){
                if(i >= coin){
                    dp[i] = Math.min(dp[i], dp[i-coin]+1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
    
}
