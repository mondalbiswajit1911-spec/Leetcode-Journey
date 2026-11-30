class Solution {
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = piles[i];
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;

                dp[i][j] = Math.max(
                    piles[i] - dp[i + 1][j],
                    piles[j] - dp[i][j - 1]
                );
            }
        }

        return dp[0][n - 1] > 0;

        // int i = 0;
        // int j = piles.length-1;
        // int Alice_point = 0;
        // int Bob_point = 0;
        // int turn  = 0;
        // while(i<=j){
        //     if(piles[i]>piles[j]){
        //         if(turn % 2 == 0){
        //         Alice_point = Alice_point + piles[i];
        //         }else{
        //             Bob_point = Bob_point + piles[i];
        //         }
        //         i++;
        //     }else{
        //         if(turn % 2==0){
        //         Alice_point = Alice_point + piles[j];
        //         }else{
        //             Bob_point = Bob_point + piles[j];
        //         }
        //         j--;
        //     }
        //     turn++;
        // }
        // return Alice_point>Bob_point;
    }
}