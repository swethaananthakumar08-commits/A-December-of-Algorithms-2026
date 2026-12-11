import java.util.*;
public class Cipher_Crate_Sorting {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String arr[]=new String[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.next();
        }
        HashMap<String,List<String>> map=new HashMap<>();
        int count=0;
        for(String x:arr){
            char ch[]=x.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<String>());
            }
            map.get(key).add(x);
        }
        int max=0;
        for(String x:map.keySet()){
            count++;
            max=Math.max(max,x.length());
        }
        System.out.print(count+" "+max);
        sc.close();
    }
    
}
