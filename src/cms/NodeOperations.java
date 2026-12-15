package cms;

public class NodeOperations {
    static Node head=null;
    public static Node insert(Node head,String data){
        Node temp=new Node(data);
        if(head==null) {
            head = new Node(data);
        }else{
            Node t=head;
            while(t.next!=null){
                t=t.next;
            }
            t.next=temp;
        }
        return  head;
    }

    public static boolean isLoop(Node head){
        Node slow=head;
        Node fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

//    public void print(Node head){
//      Node temp=head;
//
//        while(temp!=null){
//            System.out.print(temp.data+" ");
//            temp=temp.next;
//        }
//    }

    public static void main(String[] args) {
        head=new Node("A");
        head.next=new Node("B");
        head.next.next=new Node("C");
        head.next.next.next=new Node("D");
        head.next.next.next.next= head.next;
        System.out.println(isLoop(head));
//        print(head);
    }

}
