package cache;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> extends LinkedHashMap<K,V> {
    int cap;
    public LRUCache(int cap) {
        super(cap, 0.75f, true);
        this.cap = cap;
    }

    @Override
    public V get(Object key) {
        return super.get(key);
    }




    @Override
    protected boolean removeEldestEntry(Map.Entry<K,V> eldest) {
        return super.removeEldestEntry(eldest);
    }

    @Override
    synchronized public V put(K key, V value) {
        return super.put(key, value);
    }

    @Override
    synchronized public V remove(Object key) {
        return super.remove(key);
    }
}
