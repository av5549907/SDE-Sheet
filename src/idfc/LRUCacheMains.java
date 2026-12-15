package idfc;

import idfc.lru.LRUCache;

public class LRUCacheMains {
    public static void main(String[] args) {
        LRUCache cache=new LRUCache(2);
        cache.put(1,24);
        cache.put(2,43);
    }
}
