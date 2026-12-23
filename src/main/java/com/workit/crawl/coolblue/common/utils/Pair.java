
package com.workit.crawl.coolblue.common.utils;

public class Pair<K, V> {

    private K key;
    private V value;

    public Pair() {}

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void put(K key, V value){
        this.key = key;
        this.value = value;
    }

    public void setKey(K key) {
        this.key = key;
    }

    /**
     * Key and Value need to be set to consider that a pair is not empty
     */
    public boolean isEmpty(){
        return key == null || value == null;
    }
}
