package leetcode.num101_150;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class code146_LRU缓存机制 {
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(2);
        lruCache.put(1,0);
        lruCache.put(2,2);
        lruCache.get(1);
        lruCache.put(3,3);
        lruCache.get(2);
        lruCache.put(4,4);
        int p = lruCache.get(1);
        System.out.println(p);
    }
}

class LRUCache {
    static class H {
        int key;
        int value;
        H before;
        H next;
    }

    Map<Integer,H> map;
    H header;
    H last;
    int capacity = 0;
    public LRUCache(int capacity) {
        map = new HashMap<Integer,H>(capacity);
        header = new H();
        last = new H();
        header.next = last;
        last.before = header;
        this.capacity = capacity;
    }


    public int get(int key) {
        H find = map.get(key);
        if (find == null){
            return -1;
        }

        find = delete(key);
        push(find);
        return find.value;
    }

    public void put(int key, int value) {
        if (map.size()>=capacity&&!map.containsKey(key)){
            pop();
        }
        H find = delete(key);
        if (find == null){
            find = create(key,value);
        }
        find.value = value;
        push(find);
    }

    public void push(H find){
        find.before = last.before;
        find.next = last;
        last.before.next = find;
        last.before = find;
        map.put(find.key,find);
    }

    public H create(int key ,int value){
        H find = new H();
        find.key = key;
        find.value = value;
        return find;
    }

    public boolean pop(){
        if (header.next == last){
            return false;
        }
        H now = delete(header.next.key);
        return now != null;
    }

    public H delete(int key){
        H now = map.get(key);
        if (now==null){
            return null;
        }else{
            map.remove(key);
        }
        now.next.before = now.before;
        now.before.next= now.next;
        return now;
    }
}

