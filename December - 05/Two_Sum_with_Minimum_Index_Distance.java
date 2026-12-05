import java.util.*;
public class Two_Sum_with_Minimum_Index_Distance {
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int T=sc.nextInt();
    int D=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int p1=-1;
    int p2=-1;
    HashMap<Integer,Integer>map =new HashMap<>();
    for(int i=0;i<n;i++){
        if(map.containsKey(T-arr[i]) && Math.abs(map.get(T-arr[i])-i)>=D){
            p1=map.get(T-arr[i]);
            p2=i;
            break;
        }
        else{
            map.putIfAbsent(arr[i],i);
        }
    }
    System.out.println(p1+" "+p2);
    sc.close();
 }   
}
