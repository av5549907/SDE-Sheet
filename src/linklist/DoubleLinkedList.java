package linklist;

public class DoubleLinkedList {
    Node head=null;
    Node tail=null;
    Node createLinkedList(Node head,int data){
        Node temp=new Node(data);
        if(head==null){
            head=temp;
            tail=temp;
            return  head;
        }
        Node t=head;
        while(t.next!=null){
            t=t.next;
        }
        t.next=temp;
        temp.prev=t;
        tail=temp;
       return head;
    }
    Node deleteMiddleElementOfLinkedList(int data){
        Node t=head;
        while(t.next!=null){
            if(t.data==data){
                t.prev.next=t.next;
                t.next.prev=t.prev;
                return head;
            }
        }
        return head;
    }
}
