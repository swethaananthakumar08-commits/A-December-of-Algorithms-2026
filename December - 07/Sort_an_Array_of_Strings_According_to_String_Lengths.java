import java.util.*;
public class Sort_an_Array_of_Strings_According_to_String_Lengths {
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
 int n=sc.nextInt();
 String arr[]=new String[n];
 for(int i=0;i<n;i++){
    arr[i]=sc.next();
 }
 Arrays.sort(arr,Comparator.comparingInt(String::length));
 for(int i=0;i<n;i++){
    System.out.print(arr[i]+" ");
 }
 sc.close();  
 } 
}
