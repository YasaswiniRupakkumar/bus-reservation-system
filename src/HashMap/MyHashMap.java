package HashMap;

import java.util.*;

public class MyHashMap <R, T>{
    int capacity, size;
    List<List<Pair<R, T>>> hashMap;

    public MyHashMap() {
        size = 0;
        capacity = 10;
        hashMap = new ArrayList<>(capacity);
        for(int i = 0; i < capacity; i++) {
            hashMap.add(new ArrayList<>());
        }
    }

    private int hashFunction(R key) {
        return Math.abs(key.hashCode() % capacity);
    }

    private double calLoadFactor() {
        return (double) size / capacity;
    }

    private void resize() {
        capacity = capacity * 2;
        List<List<Pair<R, T>>> tempHashMap = new ArrayList<>(capacity);
        for(int i = 0; i < capacity; i++) {
            tempHashMap.add(new ArrayList<>());
        }

        for(List<Pair<R, T>> bucket : hashMap) {
            for(Pair<R, T> pair : bucket) {
                tempHashMap = putCall(pair.key, pair.value, tempHashMap, false);
            }
        }

        this.hashMap = tempHashMap;
    }

    public List<List<Pair<R, T>>> put(R key, T data) {
        return putCall(key, data, this.hashMap, true);
    }

    // Main - add
    private List<List<Pair<R, T>>> putCall(R key, T data, List<List<Pair<R, T>>> targetArray, boolean addSize) {
        if (addSize) {
            if (calLoadFactor() > 0.75) {
                resize();
                targetArray = this.hashMap;
            }
        }
        int index = hashFunction(key);
        List<Pair<R, T>> bucket = targetArray.get(index);

        for(Pair<R, T> pair: bucket){
            if(pair.key.equals(key)) {
                return null;
            }
        }

        bucket.add(new Pair<>(key, data));
        if (addSize) {
            size++;
        }
        return targetArray;
    }

    // Main - View, update
    public T get(R key) {
        int index = hashFunction(key);
        for(Pair<R, T> pair : hashMap.get(index)) {
            if(pair.key.equals(key)) {
                return pair.value;
            }
        }
        return null;
    }

    // Main - delete
    public boolean delete(R key) {
        int index = hashFunction(key);

        Iterator<Pair<R, T>> it = hashMap.get(index).iterator();

        while(it.hasNext()) {
            Pair<R, T> pair = it.next();
            if (pair.key.equals(key)) {
                it.remove();
                size--;
                return true;
            }
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    // Main - update
    public boolean update(R key, T value) {
        int index = hashFunction(key);

        List<Pair<R, T>> bucket = hashMap.get(index);

        for(Pair<R, T> pair : bucket) {
            if (pair.key.equals(key)) {
                pair.value = value;
                return true;
            }
        }
        return false;
    }

    public List<T> getAll() {
        List<T> all = new ArrayList<>();
        for (List<Pair<R, T>> bucket : hashMap) {
            for(Pair<R, T> pair : bucket) {
                all.add(pair.value); // Adding each T Object
            }
        }
        return all;
    }

    public boolean isEmpty() {
        return  size == 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        // Track whether this is the last key
        boolean isFirst = true;

        // Iterate through all the inner lists in the main hashMap
        for (int i = 0; i < hashMap.size(); i++) {
            List<Pair<R, T>> innerList = hashMap.get(i);

            // Iterate through each Pair in the inner list
            for (int j = 0; j < innerList.size(); j++) {
                Pair<R, T> pair = innerList.get(j);

                if (!isFirst) {
                    sb.append(", ");  // Add a comma before all but the first key
                }
                sb.append(pair.getKey());  // Append the key

                // After appending the first key, we set isFirst to false
                isFirst = false;
            }
        }

        sb.append("]");
        return sb.toString();
    }
}
