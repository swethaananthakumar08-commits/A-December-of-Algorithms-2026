import java.util.*;
public class Maintenance_Windows {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[][] arr=new int[n][2];
    for(int i=0;i<n;i++){
        int a=sc.nextInt();
        int b=sc.nextInt();
        arr[i][0]=a;
        arr[i][1]=b;
    }
    List<int[]> res=new ArrayList<>();
    Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));
    for(int[] curr:arr){
        if(res.isEmpty() || curr[0]>res.get(res.size()-1)[1]){
            res.add(curr);
        }
        else{
            int[] last=res.get(res.size()-1);
            last[1]=Math.max(last[1],curr[1]);
        }
    }
    int sum=0;
    for(int[] x:res){
        sum+=(long)(x[1]-x[0])+1;
    }
    System.out.print(res.size()+" "+sum);
    sc.close();
   } 
}
