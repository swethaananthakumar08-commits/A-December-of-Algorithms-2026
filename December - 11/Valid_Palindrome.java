import java.util.*;
public class Valid_Palindrome {
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    int n=s.length();
    int i=0;
    int j=n-1;
    s=s.toLowerCase();
    while(i<j){
        while(i<j && !Character.isLetterOrDigit(s.charAt(i))){
            i++;
        }
        while(j>i && !Character.isLetterOrDigit(s.charAt(j))){
            j--;
        }
        if(s.charAt(i)!=s.charAt(j)){
            System.out.println("false");
            return;
        }
        else{
            i++;
            j--;
        }
    }
    System.out.println("true");
    sc.close();
 }   
}
