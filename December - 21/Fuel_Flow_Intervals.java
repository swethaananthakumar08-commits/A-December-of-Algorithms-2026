import java.util.*;
public class Fuel_Flow_Intervals {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        HashMap<Integer,Integer> map=new HashMap<>();
        int nums[]=new int[n];
        int count=0;
        int sum=0;
        map.put(0,1);
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
            sum=sum+nums[i];
            count+=map.getOrDefault(sum-k,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(count);
        sc.close();
    }
    
}
