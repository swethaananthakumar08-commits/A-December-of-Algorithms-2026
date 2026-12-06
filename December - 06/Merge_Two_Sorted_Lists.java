import java.util.*;
class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
        this.next=null;
    }
}
public class Merge_Two_Sorted_Lists {
    static ListNode create(Scanner sc, int n){
        ListNode head=null;
        ListNode temp=null;
        int val;
        for(int i=0;i<n;i++){
            val=sc.nextInt();
            ListNode node=new ListNode(val);
            if(head==null){
                head=node;
                temp=node;
            }
            else{
                temp.next=node;
                temp=node;
            }
        }
        return head;

    }
    static ListNode merge(ListNode list1,ListNode list2){
        while(list1!=null && list1.val<0){
            list1=list1.next;
        }
        while(list2!=null && list2.val<0){
            list2=list2.next;
        }
        ListNode head=new ListNode(0);
        ListNode temp=head;
        while(list1!=null && list2!=null){
           if(list1.val<list2.val){
            temp.next=list1;
            list1=list1.next;
            temp=temp.next;
           }
           else{
            temp.next=list2;
            list2=list2.next;
            temp=temp.next;
           }  
        }
        if(list1!=null){
            temp.next=list1;
        }
        if(list2!=null){
            temp.next=list2;
        }
        return head.next;

    }
    static void print(ListNode result){
        if(result==null){
            System.out.println("[]");
            return;
        }
        ListNode temp=result;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        ListNode list1=create(sc,n);
        ListNode list2=create(sc,m);
        ListNode result=merge(list1,list2);
        print(result);
        sc.close();
    }
}
