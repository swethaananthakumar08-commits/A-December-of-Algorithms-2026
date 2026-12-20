import java.util.*;
public class Telemetry_Climb {
    public static void main(String[] arsg){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        int[] dp=new int[n];
        long[] count=new long[n];
        long mod=1000000007;
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
            dp[i]=1;
            count[i]=1;
        }
        int max=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j]){
                    if(dp[i]<dp[j]+1){
                        dp[i]=dp[j]+1;
                        count[i]=count[j];
                    }
                    else if(dp[i]==dp[j]+1){
                        count[i]=(count[i]+count[j]) % mod;
                    }
                }
            }
            max=Math.max(max,dp[i]);
        }
        long total=0;
        for(int i=0;i<n;i++){
            if(dp[i]==max){
                total=(total+count[i])%mod;
            }
        }
        System.out.println(max+" "+total);
        sc.close();
    }
    
}
