import java.util.*;
public class Median_of_Two_Sorted_Arrays {
    static double median(int[] n1,int[] n2,int m,int n){
        if(n1.length>n2.length){
            return median(n2,n1,n,m);
        }
        int low=0;
        int high=m;
        int left=(n+m+1)/2;
        while(low<=high){
            int cut1=(low+high)/2;
            int cut2=left-cut1;
            int left1=(cut1==0)?Integer.MIN_VALUE:n1[cut1-1];
            int left2=(cut2==0)?Integer.MIN_VALUE:n2[cut2-1];
            int right1=(cut1==m)?Integer.MAX_VALUE:n1[cut1];
            int right2=(cut2==n)?Integer.MAX_VALUE:n2[cut2];
            if(left1<=right2 && left2<=right1){
                if((m+n)%2==0){
                    return (Math.max(left1,left2)+(double)Math.min(right1,right2))/2.0;
                }
                else{
                    return (double)Math.max(left1,left2);
                }
            }
            else if(left1>right2){
                high=cut1-1;
            }
            else{
                low=cut1+1;
            }

        }
        return 0.0;

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int n1[]=new int[m];
        int n2[]=new int[n];
        for(int i=0;i<m;i++){
            n1[i]=sc.nextInt();
        }
        for(int j=0;j<n;j++){
            n2[j]=sc.nextInt();
        }
        double med=median(n1,n2,m,n);
        System.out.printf("%.5f%n",med);

        sc.close();
    }
    
}
