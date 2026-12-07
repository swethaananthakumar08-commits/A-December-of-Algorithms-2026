import java.util.*;
public class The_Smart_Campus_Resource_Tracker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long arr[]=new long[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextLong();
        }
        long sum=0;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
            arr[i]=sum;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
