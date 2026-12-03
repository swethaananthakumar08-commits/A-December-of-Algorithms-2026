import java.util.*;
public class swetha_Roman_Numeral_Converter_with_Digit_Sum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int sum=0;
        for(int i=0;i<s.length();i++){
            int curr=getValue(s.charAt(i));
            int next=(i+1!=s.length()) ? getValue(s.charAt(i+1)):0;
            if(curr<next){
                sum=sum-curr;
            }
            else{
                sum=sum+curr;
            }
        }
        int total=digitSum(sum);
        System.out.println(sum+"\t"+total);
        sc.close();
    }
    static int digitSum(int num){
        int sum=0;
        if(num<10){
            return num;
        }
        while(num>0){
            int d=num%10;
            sum=sum+d;
            num=num/10;
        }
        return sum;

    }
    static int getValue(char ch){
        switch(ch){
            case 'I':return 1;
            case 'V':return 5;
            case 'X':return 10;
            case 'L':return 50;
            case 'C':return 100;
            case 'D':return 500;
            case 'M':return 1000;
            default:return 0;
            
        }
    }
}
