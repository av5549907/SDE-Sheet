package idfc.lru;

public class LRUCacheMain {
    public static void main(String[] args) {
        LRUCache cache=new LRUCache(2);
        cache.put(1,12);
        cache.put(2,14);
        cache.print();
        System.out.println();
        cache.put(1,45);
        cache.print();
        System.out.println();
    }
}
