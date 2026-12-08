import java.util.*;
public class Smallest_Subarray_with_Sum_Greater_Than_a_Given_Value {
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int x=sc.nextInt();
    int arr[] =new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int min=Integer.MAX_VALUE;
    int sum=0;
    int l=0;
    for(int r=0;r<n;r++){
        sum=sum+arr[r];
        while(sum>x && l<n){
            min=Math.min(min,r-l+1);
            sum=sum-arr[l];
            l++;
        }
    }
    if(min==Integer.MAX_VALUE){
        System.out.println(0);
    }
    else{
        System.out.println(min);
    }
    
    sc.close();
 } 
}
