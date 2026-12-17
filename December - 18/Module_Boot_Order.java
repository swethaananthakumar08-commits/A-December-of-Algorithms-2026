import java.util.*;
public class Module_Boot_Order {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int n=sc.nextInt();
        int m=sc.nextInt();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        int[] ind=new int[n];
        for(int i=0;i<m;i++){
            int a=sc.nextInt();//independent 
            int b=sc.nextInt(); // dependent neighbour
            list.get(a).add(b);
            ind[b]++;
        }
        for(int i=0;i<n;i++){
            if(ind[i]==0){
                pq.offer(i);
            }
        }
        int ans[]=new int[n];
        int k=0;
        while(!pq.isEmpty()){
            int curr=pq.poll();
            ans[k++]=curr;
            for(int x:list.get(curr)){
                ind[x]--;
                if(ind[x]==0){
                    pq.offer(x);
                }
            }
        }
        if(k!=n){
            System.out.println(-1);
        }
        else{
            for(int i:ans){
                System.out.print(i+" ");
            }
        }
        sc.close();
    }
}
