package cms;

public class Node {
    public String data;
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }

    public void print(Node head){
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

}
