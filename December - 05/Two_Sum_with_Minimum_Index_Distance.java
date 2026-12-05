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
    for(int j=1;j<n;j++){
        for(int i=0;i<j;i++){
            if(arr[i]+arr[j]==T && j-i>=D){
                p1=i;
                p2=j;
                break;
            }
        }
        if(p1!=-1){
            break;
        }
    }
    System.out.println(p1+" "+p2);
    sc.close();
 }   
}
