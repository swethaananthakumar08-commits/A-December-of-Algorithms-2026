import java.util.*;
public class Cargo_Balance_Triples {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int count=0;
    int l,r;
    Arrays.sort(arr);
    for(int i=0;i<n;i++){
        if(i>0 && arr[i]==arr[i-1]){
            continue;
        }
        l=i+1;
        r=n-1;
        while(l<r){
            if(arr[i]+arr[l]+arr[r]==0){
                count++;
                l++;
                while(l<r && arr[l]==arr[l-1]){
                    l++;
                }
                r--;
                while(r>l && arr[r]==arr[r+1]){
                    r--;
                }
            }
            else if(arr[i]+arr[l]+arr[r]<0){
                l++;
            }
            else{
                r--;
            }
        }
    }
    System.out.println(count);
    sc.close();
    }
    
}
