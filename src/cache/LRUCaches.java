package cache;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCaches<K,V> extends LinkedHashMap<K, V> {
    int CAP;
    LRUCaches(int CAP){
        super(CAP,0.75f,true);
        this.CAP=CAP;
    }

    @Override
    synchronized public  V put(K Key,V Value){
       return super.put(Key,Value);
    }

    @Override
    synchronized public V remove(Object key){
        return super.remove(key);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return super.removeEldestEntry(eldest);
    }
}
