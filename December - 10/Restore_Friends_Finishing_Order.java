import java.util.*;
public class Restore_Friends_Finishing_Order {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    int orders[]=new int[n];
    int friends[]=new int[m];
    for(int i=0;i<n;i++){
        orders[i]=sc.nextInt();
    }
    for(int i=0;i<m;i++){
        friends[i]=sc.nextInt();
    }
    HashMap<Integer,Integer> map=new HashMap<>();
    for(int i=0;i<m;i++){
        map.put(friends[i],i);
    }
    int ans[]=new int[m];
    int k=0;
    for(int i=0;i<n;i++){
        if(map.containsKey(orders[i])){
            ans[k++]=orders[i];
        }
    }
    for(int i=0;i<m;i++){
        System.out.print(ans[i]+" ");
    }
    sc.close();
  }  
    
}
