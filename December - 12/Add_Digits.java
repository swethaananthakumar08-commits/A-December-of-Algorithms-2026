import java.util.*;
public class Add_Digits {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num==0){
            System.out.println(num);
        }
        else{
            int ans=1+(num-1)%9;
            System.out.println(ans);
        }
        sc.close();
    }
}
