package idfc.lru;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private static class Node {
        int key;
        int value;
        Node next,prev;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "key=" + key +
                    ", value=" + value +
                    '}';
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head; // Most recently used boundary
    private final Node tail; // Least recently used boundary

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    public  int get(int key){
        Node node=cache.get(key);
        if(node==null){
            return -1;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(int key,int val){
       Node node=cache.get(key);
       if(node!=null){
           node.value=val;
           moveToHead(node);
       }else {
           Node newNode=new Node(key,val);
           cache.put(key,newNode);
           addToHead(newNode);
           if(cache.size()>capacity){
               Node lru=removeTail();
               cache.remove(lru.key);
           }
       }
    }


    public void moveToHead(Node node){
        removeNode(node);
        addToHead(node);

    }

    public void addToHead(Node node){
        node.prev=head;
        node.next=head.next;
        head.next.prev=node;
        head.next=node;

    }

    public void removeNode(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;

    }

    public Node removeTail(){
        Node lru=tail.prev;
        removeNode(lru);
        return lru;
    }
    public void print(){
        cache.entrySet().stream().forEach(x-> System.out.print(x.getValue()+" "));
    }
}
