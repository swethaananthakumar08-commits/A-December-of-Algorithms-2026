import java.util.*;
public class Project_TRIFLOW_Detect_the_Three_Phase_Traffic_Pattern {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int p=-1,q=-1;
    int i=0;
    while(i+1<n && arr[i]<arr[i+1]){
        i++;
    }
    p=i;
    if(p==0){
        System.out.println("false");
        return;

    }
    while(i+1<n && arr[i]>arr[i+1]){
        i++;
    } 
    q=i;
    while(i+1<n && arr[i]<arr[i+1]){
        i++;
    }
    if(p<q && q<n-1 && i==n-1){
        System.out.println("true");
    }
    else{
        System.out.println("false");
    }
    sc.close();
}    
}
