package HashMap;

public class Pair <K, V>{
    K key;
    public V value;

    public Pair(K k, V v) {
        this.key = k;
        this.value = v;
    }

    public K getKey() {
        return key;
    }
}
