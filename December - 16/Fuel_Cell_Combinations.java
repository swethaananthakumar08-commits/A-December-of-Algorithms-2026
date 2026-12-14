import java.util.*;
public class Fuel_Cell_Combinations {
    static final int MOD = 1_000_000_007;
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int amount=sc.nextInt();
        int[] coins=new int[n];
        for(int i=0;i<n;i++){
            coins[i]=sc.nextInt();
        }
        int[][] dp=new int[amount+1][n];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int ans=solve(coins,amount,0,dp);
        //to find no of combinations
        int[] ways=new int[amount+1];
        Arrays.fill(ways,0);
        ways[0]=1;
        int tot=combination(coins,amount,ways);
        if(ans>amount){
            System.out.println("-1 "+"0");
            return;
            
        }
        System.out.println(ans+" "+tot);

        sc.close();
    }
    static int solve(int[] coins,int amount,int index,int[][] dp){
        if(amount==0){
            return 0;
        }
        if(amount<0||index==coins.length){
            return Integer.MAX_VALUE/2;
        }
        if(dp[amount][index]!=-1){
            return dp[amount][index];
        }
        int take=1+solve(coins,amount-coins[index],index,dp);
        int notTake=solve(coins,amount,index+1,dp);
        dp[amount][index]=Math.min(take,notTake);
        return dp[amount][index];

    }
    static int combination(int[] coins,int amount,int[] ways){
        for(int c:coins){
            for(int i=c;i<=amount;i++){
                ways[i]=(int)(((long)ways[i]+ways[i-c])%MOD);
            }
        }
        return ways[amount];
    }
}
